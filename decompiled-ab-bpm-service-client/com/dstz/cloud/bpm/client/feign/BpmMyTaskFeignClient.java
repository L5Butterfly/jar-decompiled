/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.dstz.base.api.vo.ApiResponse
 *  com.dstz.base.api.vo.PageListVO
 *  org.springframework.cloud.openfeign.FeignClient
 *  org.springframework.web.bind.annotation.PostMapping
 *  org.springframework.web.bind.annotation.RequestBody
 */
package com.dstz.cloud.bpm.client.feign;

import com.dstz.base.api.vo.ApiResponse;
import com.dstz.base.api.vo.PageListVO;
import com.dstz.cloud.bpm.client.dto.AbPageDTO;
import com.dstz.cloud.bpm.client.dto.BpmApplyTaskListQuery;
import com.dstz.cloud.bpm.client.dto.BpmApproveListQuery;
import com.dstz.cloud.bpm.client.dto.BpmDraftListQuery;
import com.dstz.cloud.bpm.client.dto.BpmMyDefinitionListQuery;
import com.dstz.cloud.bpm.client.dto.BpmTodoTaskListQuery;
import com.dstz.cloud.bpm.client.vo.BpmDefinitionVO;
import com.dstz.cloud.bpm.client.vo.BpmInstanceVO;
import com.dstz.cloud.bpm.client.vo.BpmTaskApproveVO;
import com.dstz.cloud.bpm.client.vo.BpmTaskVO;
import java.util.List;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(contextId="bpmMyTaskFeignClient", name="${ab.cloud.bpm.service-id:ab-bpm}", path="${ab.cloud.bpm.context-path:/ab-bpm}/bpm/my")
public interface BpmMyTaskFeignClient {
    @PostMapping(value={"/todoTaskList"}, produces={"application/json"}, consumes={"application/json"})
    public ApiResponse<PageListVO<BpmTaskVO>> todoTaskList(@RequestBody AbPageDTO<BpmTodoTaskListQuery> var1);

    @PostMapping(value={"/applyTaskList"}, produces={"application/json"}, consumes={"application/json"})
    public ApiResponse<PageListVO<BpmInstanceVO>> applyTaskList(@RequestBody AbPageDTO<BpmApplyTaskListQuery> var1);

    @PostMapping(value={"/definitionList"}, produces={"application/json"}, consumes={"application/json"})
    public ApiResponse<List<BpmDefinitionVO>> definitionList(@RequestBody AbPageDTO<BpmMyDefinitionListQuery> var1);

    @PostMapping(value={"/approveList"}, produces={"application/json"}, consumes={"application/json"})
    public ApiResponse<PageListVO<BpmTaskApproveVO>> approveList(@RequestBody AbPageDTO<BpmApproveListQuery> var1);

    @PostMapping(value={"/draftList"}, produces={"application/json"}, consumes={"application/json"})
    public ApiResponse<PageListVO<BpmInstanceVO>> draftList(@RequestBody AbPageDTO<BpmDraftListQuery> var1);
}

