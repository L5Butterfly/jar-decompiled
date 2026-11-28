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
import com.dstz.cloud.bpm.client.dto.AddPostscriptDTO;
import com.dstz.cloud.bpm.client.dto.BpmGetOpinionDTO;
import com.dstz.cloud.bpm.client.dto.BpmInstanceActionDTO;
import com.dstz.cloud.bpm.client.dto.BpmInstanceListJsonQuery;
import com.dstz.cloud.bpm.client.dto.GetBpmInstanceDataDTO;
import com.dstz.cloud.bpm.client.vo.BpmBusDataVO;
import com.dstz.cloud.bpm.client.vo.BpmFormDataVO;
import com.dstz.cloud.bpm.client.vo.BpmInstanceBizVO;
import com.dstz.cloud.bpm.client.vo.BpmInstanceChildrenVO;
import com.dstz.cloud.bpm.client.vo.BpmInstanceVO;
import com.dstz.cloud.bpm.client.vo.BpmTaskOpinionVO;
import java.util.List;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(contextId="bpmInstanceFeignClient", name="${ab.cloud.bpm.service-id:ab-bpm}", path="${ab.cloud.bpm.context-path:/ab-bpm}/bpm/instance")
public interface BpmInstanceFeignClient {
    @PostMapping(value={"/doAction"}, produces={"application/json"}, consumes={"application/json"})
    public ApiResponse<Object> doAction(@RequestBody BpmInstanceActionDTO var1);

    @PostMapping(value={"/getInstanceData"}, produces={"application/json"}, consumes={"application/json"})
    public ApiResponse<BpmBusDataVO> getInstanceData(@RequestBody GetBpmInstanceDataDTO var1);

    @GetMapping(value={"/getStartFlowData"}, produces={"application/json"})
    public ApiResponse<BpmFormDataVO> getStartFlowData(@RequestParam(value="defKey") String var1, @RequestParam(value="isMobile") Boolean var2);

    @GetMapping(value={"/getDraftData"}, produces={"application/json"})
    public ApiResponse<BpmFormDataVO> getDraftData(@RequestParam(value="instId") String var1, @RequestParam(value="isMobile") Boolean var2);

    @GetMapping(value={"/toForbidden"}, produces={"application/json"})
    public ApiResponse<String> toForbidden(@RequestParam(value="id") String var1, @RequestParam(value="forbidden") Boolean var2);

    @GetMapping(value={"/getInstanceAndChildren"}, produces={"application/json"})
    public ApiResponse<BpmInstanceChildrenVO> getInstanceAndChildren(@RequestParam(value="id") String var1);

    @PostMapping(value={"/getBizInstanceData"}, produces={"application/json"}, consumes={"application/json"})
    public ApiResponse<BpmBusDataVO> getBizInstanceData(@RequestBody GetBpmInstanceDataDTO var1);

    @GetMapping(value={"/getInstanceListByBizIds"}, produces={"application/json"}, consumes={"application/json"})
    public ApiResponse<List<BpmInstanceBizVO>> getInstanceListByBizIds(@RequestParam(value="bizIds") List<String> var1);

    @PostMapping(value={"/addPostscript"}, produces={"application/json"}, consumes={"application/json"})
    public ApiResponse<String> addPostscript(@RequestBody AddPostscriptDTO var1);

    @PostMapping(value={"/listJson"}, produces={"application/json"}, consumes={"application/json"})
    public ApiResponse<PageListVO<BpmInstanceVO>> listJson(@RequestBody AbPageDTO<BpmInstanceListJsonQuery> var1);

    @GetMapping(value={"/remove"}, produces={"application/json"})
    public ApiResponse<Void> remove(@RequestParam(value="id") String var1);

    @PostMapping(value={"/getOpinion"}, produces={"application/json"}, consumes={"application/json"})
    public ApiResponse<List<BpmTaskOpinionVO>> getOpinion(@RequestBody BpmGetOpinionDTO var1);
}

