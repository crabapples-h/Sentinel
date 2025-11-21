/*
 * Copyright 1999-2018 Alibaba Group Holding Ltd.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.alibaba.csp.sentinel.dashboard.rule.nacos;

import org.springframework.beans.factory.annotation.Autowired;

/**
 * @author Ms.He
 * 2025-11-21 07:37
 * e-mail crabapples.cn@gmail.com
 * qq 294046317
 * pc-name mshe
 */
public final class NacosConfigUtil {
    public static String GROUP_ID = "DEFAULT_GROUP";
    public static final String GLOBAL_DATA_ID_POSTFIX = ".json";

    //  流控规则
    public static final String FLOW_DATA_ID_POSTFIX = "-FLOW";
    // 热点参数规则
    public static final String PARAM_FLOW_DATA_ID_POSTFIX = "-PARAM_FLOW";
    // 熔断规则
    public static final String DEGRADE_DATA_ID_POSTFIX = "-DEGRADE";
    // 授权规则
    public static final String AUTHORITY_DATA_ID_POSTFIX = "-AUTHORITY_FLOW";
    // 系统规则
    public static final String SYSTEM_DATA_ID_POSTFIX = "-SYSTEM";
    // api分组
    public static final String API_DEFINITION_DATA_ID_POSTFIX = "-API_DEFINITION";
    // 网关流控规则
    public static final String GATEWAY_FLOW_DATA_ID_POSTFIX = "-GATEWAY_FLOW";

    public static final String CLUSTER_MAP_DATA_ID_POSTFIX = "-cluster-map";

    /**
     * cc for `cluster-client`
     */
    public static final String CLIENT_CONFIG_DATA_ID_POSTFIX = "-cc-config";
    /**
     * cs for `cluster-server`
     */
    public static final String SERVER_TRANSPORT_CONFIG_DATA_ID_POSTFIX = "-cs-transport-config";
    public static final String SERVER_FLOW_CONFIG_DATA_ID_POSTFIX = "-cs-flow-config";
    public static final String SERVER_NAMESPACE_SET_DATA_ID_POSTFIX = "-cs-namespace-set";

    private NacosConfigUtil() {
    }


    public static String getApiDefinitionDataId(String appName) {
        return String.format("%s-%s%s", API_DEFINITION_DATA_ID_POSTFIX, appName, GLOBAL_DATA_ID_POSTFIX);
    }


    public static String getGatewayFlowDataId(String appName) {
        return String.format("%s-%s%s", GATEWAY_FLOW_DATA_ID_POSTFIX, appName, GLOBAL_DATA_ID_POSTFIX);
    }


    public static String getSystemRuleDataId(String appName) {
        return String.format("%s-%s%s", appName, SYSTEM_DATA_ID_POSTFIX, GLOBAL_DATA_ID_POSTFIX);
    }

    public static String getAuthorityRuleDataId(String appName) {
        return String.format("%s-%s%s", appName, AUTHORITY_DATA_ID_POSTFIX, GLOBAL_DATA_ID_POSTFIX);
    }

    public static String getDegradeRuleDataId(String appName) {
        return String.format("%s-%s%s", appName, DEGRADE_DATA_ID_POSTFIX, GLOBAL_DATA_ID_POSTFIX);
    }

    public static String getParamRuleDataId(String appName) {
        return String.format("%s-%s%s", appName, PARAM_FLOW_DATA_ID_POSTFIX, GLOBAL_DATA_ID_POSTFIX);
    }

    public static String getFlowRuleDataId(String appName) {
        return String.format("%s-%s%s", appName, FLOW_DATA_ID_POSTFIX, GLOBAL_DATA_ID_POSTFIX);
    }
}
