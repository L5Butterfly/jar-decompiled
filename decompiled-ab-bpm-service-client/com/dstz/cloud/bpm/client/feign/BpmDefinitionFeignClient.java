/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.dstz.base.api.vo.ApiResponse
 *  com.dstz.base.api.vo.PageListVO
 *  org.springframework.cloud.openfeign.FeignClient
 *  org.springframework.web.bind.annotation.GetMapping
 *  org.springframework.web.bind.annotation.PostMapping
 *  org.springframework.web.bind.annotation.RequestBody
 *  org.springframework.web.bind.annotation.RequestParam
 */
package com.dstz.cloud.bpm.client.feign;

import com.dstz.base.api.vo.ApiResponse;
import com.dstz.base.api.vo.PageListVO;
import com.dstz.cloud.bpm.client.dto.AbPageDTO;
import com.dstz.cloud.bpm.client.dto.BpmDefinitionListJsonQuery;
import com.dstz.cloud.bpm.client.dto.BpmDefinitionSaveDTO;
import com.dstz.cloud.bpm.client.vo.BpmDefinitionVO;
import java.util.Map;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(contextId="bpmDefinitionFeignClient", name="${ab.cloud.bpm.service-id:ab-bpm}", path="${ab.cloud.bpm.context-path:/ab-bpm}/bpm/definition")
public interface BpmDefinitionFeignClient {
    @GetMapping(value={"/get"}, produces={"application/json"})
    public ApiResponse<BpmDefinitionVO> get(@RequestParam(value="id") String var1);

    @PostMapping(value={"/save"}, produces={"application/json"}, consumes={"application/json"})
    public ApiResponse<String> save(@RequestBody BpmDefinitionSaveDTO var1);

    @PostMapping(value={"/listJson"}, produces={"application/json"}, consumes={"application/json"})
    public ApiResponse<PageListVO<BpmDefinitionVO>> listJson(@RequestBody AbPageDTO<BpmDefinitionListJsonQuery> var1);

    @GetMapping(value={"/getAllUserTaskNode"}, produces={"application/json"})
    public ApiResponse<Map<String, String>> getAllUserTaskNode(@RequestParam(value="defId") String var1);

    @GetMapping(value={"/remove"}, produces={"application/json"})
    public ApiResponse<Void> remove(@RequestParam(value="id") String var1);

    @GetMapping(value={"/setMain"}, produces={"application/json"})
    public ApiResponse<Void> setMain(@RequestParam(value="id") String var1);
}

