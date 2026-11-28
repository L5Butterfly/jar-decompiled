/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.cloud.openfeign.FeignClient
 *  org.springframework.web.bind.annotation.GetMapping
 *  org.springframework.web.bind.annotation.RequestParam
 */
package com.ghidri.gheron.bpmorg.feign;

import com.ghidri.gheron.bpmorg.dto.IBpmGroup;
import com.ghidri.gheron.bpmorg.util.BpmApiResponse;
import java.util.Collection;
import java.util.List;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(contextId="remoteBpmGroupService", value="gheron-bpm-org-service")
public interface RemoteBpmGroupService {
    @GetMapping(value={"/innerEndpoint/groupApi/getByGroupId"}, produces={"application/json"})
    public BpmApiResponse<IBpmGroup> getByGroupId(@RequestParam(value="groupType") String var1, @RequestParam(value="groupId") String var2);

    @GetMapping(value={"/innerEndpoint/groupApi/getByGroupIds"}, produces={"application/json"})
    public BpmApiResponse<List<IBpmGroup>> getByGroupIds(@RequestParam(value="groupType") String var1, @RequestParam(value="groupIds") Collection<String> var2);

    @GetMapping(value={"/innerEndpoint/groupApi/getByGroupCode"}, produces={"application/json"})
    public BpmApiResponse<IBpmGroup> getByGroupCode(@RequestParam(value="groupType") String var1, @RequestParam(value="groupCode") String var2);

    @GetMapping(value={"/innerEndpoint/groupApi/getByGroupCodes"}, produces={"application/json"})
    public BpmApiResponse<List<IBpmGroup>> getByGroupCodes(@RequestParam(value="groupType") String var1, @RequestParam(value="groupCodes") Collection<String> var2);

    @GetMapping(value={"/innerEndpoint/groupApi/getByUserId"}, consumes={"application/json"})
    public BpmApiResponse<List<? extends IBpmGroup>> getByUserId(@RequestParam(value="userId") String var1);

    @GetMapping(value={"/innerEndpoint/groupApi/getByGroupTypeAndUserId"}, consumes={"application/json"})
    public BpmApiResponse<List<? extends IBpmGroup>> getByGroupTypeAndUserId(@RequestParam(value="groupType") String var1, @RequestParam(value="userId") String var2);
}

