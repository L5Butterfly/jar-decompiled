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
import com.dstz.cloud.bpm.client.common.SysIdentity;
import com.dstz.cloud.bpm.client.dto.AbPageDTO;
import com.dstz.cloud.bpm.client.dto.BpmTaskActionDTO;
import com.dstz.cloud.bpm.client.dto.BpmTaskListJsonQuery;
import com.dstz.cloud.bpm.client.vo.BpmFormDataVO;
import com.dstz.cloud.bpm.client.vo.BpmFreeNodeVO;
import com.dstz.cloud.bpm.client.vo.BpmTaskVO;
import java.util.List;
import java.util.Map;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(contextId="bpmTaskFeignClient", name="${ab.cloud.bpm.service-id:ab-bpm}", path="${ab.cloud.bpm.context-path:/ab-bpm}/ab-bpm/bpm/task")
public interface BpmTaskFeignClient {
    @PostMapping(value={"/doAction"}, produces={"application/json"}, consumes={"application/json"})
    public ApiResponse<BpmTaskVO> doAction(@RequestBody BpmTaskActionDTO var1);

    @PostMapping(value={"/listJson"}, produces={"application/json"}, consumes={"application/json"})
    public ApiResponse<PageListVO<BpmTaskVO>> listJson(@RequestBody AbPageDTO<BpmTaskListJsonQuery> var1);

    @GetMapping(value={"/assignTask"}, produces={"application/json"})
    public ApiResponse<Void> assignTask(@RequestParam(value="taskId") String var1, @RequestParam(value="userId") String var2);

    @GetMapping(value={"/cancelAssign"}, produces={"application/json"})
    public ApiResponse<Void> cancelAssign(@RequestParam(value="taskId") String var1);

    @GetMapping(value={"/getVariables"}, produces={"application/json"})
    public ApiResponse<Map<String, Object>> getVariables(@RequestParam(value="taskId") String var1, @RequestParam(value="isLocal", required=false) Boolean var2);

    @GetMapping(value={"/getIdentityLink"}, produces={"application/json"})
    public ApiResponse<List<SysIdentity>> getIdentityLink(@RequestParam(value="taskId") String var1);

    @GetMapping(value={"/getTasksByInstId"}, produces={"application/json"})
    public ApiResponse<List<BpmTaskVO>> getTasksByInstId(@RequestParam(value="instId") String var1);

    @PostMapping(value={"/handleNodeFreeSelectUser"}, produces={"application/json"}, consumes={"application/json"})
    public ApiResponse<BpmFreeNodeVO> handleNodeFreeSelectUser(@RequestBody BpmTaskActionDTO var1);

    @GetMapping(value={"/getTaskData"}, produces={"application/json"})
    public ApiResponse<BpmFormDataVO> getTaskData(@RequestParam(value="taskId") String var1, @RequestParam(value="isMobile", required=false) Boolean var2);
}

