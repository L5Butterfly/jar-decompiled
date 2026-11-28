/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.dstz.base.api.vo.ApiResponse
 *  org.springframework.cloud.openfeign.FeignClient
 *  org.springframework.web.bind.annotation.GetMapping
 *  org.springframework.web.bind.annotation.RequestParam
 */
package com.dstz.cloud.bpm.client.feign;

import com.dstz.base.api.vo.ApiResponse;
import com.dstz.cloud.bpm.client.vo.SysDataDictVO;
import java.util.List;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(contextId="sysDataDictFeignClient", name="${ab.cloud.bpm.service-id:ab-bpm}", path="${ab.cloud.bpm.context-path:/ab-bpm}/sys/dataDict")
public interface SysDataDictFeignClient {
    @GetMapping(value={"/getDictNodeList"}, produces={"application/json"})
    public ApiResponse<List<SysDataDictVO>> getDictNodeList(@RequestParam(value="dictKey") String var1);
}

