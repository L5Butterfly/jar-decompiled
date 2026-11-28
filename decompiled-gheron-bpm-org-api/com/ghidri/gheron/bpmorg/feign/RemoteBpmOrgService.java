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
import java.util.List;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(contextId="remoteBpmOrgService", value="gheron-bpm-org-service")
public interface RemoteBpmOrgService {
    @GetMapping(value={"/innerEndpoint/orgApi/getByOrgIdAndGrade"}, produces={"application/json"})
    public BpmApiResponse<IBpmGroup> getByOrgIdAndGrade(@RequestParam(value="orgId") String var1, @RequestParam(value="grade") String var2);

    @GetMapping(value={"/innerEndpoint/orgApi/getHierarchyByOrgId"}, produces={"application/json"})
    public BpmApiResponse<List<? extends IBpmGroup>> getHierarchyByOrgId(@RequestParam(value="orgId") String var1);

    @GetMapping(value={"/innerEndpoint/orgApi/getHierarchyByOrgIdAndGrade"}, produces={"application/json"})
    public BpmApiResponse<List<? extends IBpmGroup>> getHierarchyByOrgIdAndGrade(@RequestParam(value="orgId") String var1, @RequestParam(value="grade") String var2);
}

