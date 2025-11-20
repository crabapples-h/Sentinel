package com.alibaba.csp.sentinel.dashboard.rule.nacosPublisher;

import com.alibaba.csp.sentinel.dashboard.datasource.entity.rule.ParamFlowRuleEntity;
import com.alibaba.csp.sentinel.dashboard.rule.DynamicRulePublisher;
import com.alibaba.csp.sentinel.dashboard.rule.nacos.NacosConfigUtil;
import com.alibaba.csp.sentinel.datasource.Converter;
import com.alibaba.csp.sentinel.slots.block.flow.param.ParamFlowRule;
import com.alibaba.csp.sentinel.util.AssertUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.nacos.api.config.ConfigService;
import com.alibaba.nacos.api.config.ConfigType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class ParamRuleNacosPublisher implements DynamicRulePublisher<List<ParamFlowRuleEntity>> {
    private static final Logger logger = LoggerFactory.getLogger(ParamRuleNacosPublisher.class);

    @Autowired
    private ConfigService configService;
    @Autowired
    private Converter<List<ParamFlowRuleEntity>, String> converter;

    @Override
    public void publish(String app, List<ParamFlowRuleEntity> rules) throws Exception {
        AssertUtil.notEmpty(app, "app name cannot be empty");
        if (rules == null) {
            return;
        }
        String dataId = NacosConfigUtil.getParamRuleDataId(app);
        List<ParamFlowRule> collect = rules.stream().map(entity -> {
            ParamFlowRule rule = new ParamFlowRule();
            rule.setResource(entity.getResource());
            rule.setLimitApp(entity.getLimitApp());
            rule.setGrade(entity.getGrade());
            rule.setCount(entity.getCount());
            rule.setDurationInSec(entity.getDurationInSec());
            rule.setParamIdx(entity.getParamIdx());
            rule.setControlBehavior(entity.getControlBehavior());
            rule.setMaxQueueingTimeMs(entity.getMaxQueueingTimeMs());
            rule.setBurstCount(entity.getBurstCount());

            if (entity.getParamFlowItemList() != null) {
                rule.setParamFlowItemList(new ArrayList<>(entity.getParamFlowItemList()));
            }

            return rule;
        }).collect(Collectors.toList());
        String convert = JSON.toJSONString(collect);
        boolean status = configService.publishConfig(dataId, NacosConfigUtil.GROUP_ID, convert, ConfigType.JSON.getType());
        logger.info("配置文件:[{}],推送结果:[{}]", dataId, status);
    }
}
