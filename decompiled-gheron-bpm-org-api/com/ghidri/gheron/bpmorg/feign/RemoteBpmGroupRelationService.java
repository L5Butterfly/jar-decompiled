/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.cloud.openfeign.FeignClient
 *  org.springframework.web.bind.annotation.GetMapping
 *  org.springframework.web.bind.annotation.RequestParam
 */
package com.ghidri.gheron.bpmorg.feign;

import com.ghidri.gheron.bpmorg.dto.impl.BpmGroupDTO;
import com.ghidri.gheron.bpmorg.util.BpmApiResponse;
import java.util.List;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(contextId="remoteBpmGroupRelationService", value="gheron-bpm-org-service")
public interface RemoteBpmGroupRelationService {
    @GetMapping(value={"/innerEndpoint/groupRelationApi/getPostByGroupAndRoles"}, produces={"application/json"}, consumes={"application/x-www-form-urlencoded"})
    public BpmApiResponse<List<BpmGroupDTO>> getPostByGroupAndRoles(@RequestParam(value="orgIds", required=false) String var1, @RequestParam(value="roleKeys", required=false) String var2);

    @GetMapping(value={"/innerEndpoint/groupRelationApi/getPostByGroupParentAndRoles"}, produces={"application/json"}, consumes={"application/x-www-form-urlencoded"})
    public BpmApiResponse<List<BpmGroupDTO>> getPostByGroupParentAndRoles(@RequestParam(value="orgIds", required=false) String var1, @RequestParam(value="roleKeys", required=false) String var2);

    @GetMapping(value={"/innerEndpoint/groupRelationApi/getPostByGroupSpecicalLevelParentAndRoles"}, produces={"application/json"}, consumes={"application/x-www-form-urlencoded"})
    public BpmApiResponse<List<BpmGroupDTO>> getPostByGroupSpecicalLevelParentAndRoles(@RequestParam(value="orgIds", required=false) String var1, @RequestParam(value="parentOrgSpecicalLevel", required=false) Integer var2, @RequestParam(value="roleKeys", required=false) String var3);

    @GetMapping(value={"/innerEndpoint/groupRelationApi/getPostByGroupSpecicalTypeParentAndRoles"}, produces={"application/json"}, consumes={"application/x-www-form-urlencoded"})
    public BpmApiResponse<List<BpmGroupDTO>> getPostByGroupSpecicalTypeParentAndRoles(@RequestParam(value="orgIds", required=false) String var1, @RequestParam(value="parentOrgFilterType", required=false) Integer var2, @RequestParam(value="roleKeys", required=false) String var3);

    @GetMapping(value={"/innerEndpoint/groupRelationApi/getPostByGroupChildAndRoles"}, produces={"application/json"}, consumes={"application/x-www-form-urlencoded"})
    public BpmApiResponse<List<BpmGroupDTO>> getPostByGroupChildAndRoles(@RequestParam(value="orgIds", required=false) String var1, @RequestParam(value="roleKeys", required=false) String var2);

    @GetMapping(value={"/innerEndpoint/groupRelationApi/getPostByGroupSpecicalTypeChildAndRoles"}, produces={"application/json"}, consumes={"application/x-www-form-urlencoded"})
    public BpmApiResponse<List<BpmGroupDTO>> getPostByGroupSpecicalTypeChildAndRoles(@RequestParam(value="orgIds", required=false) String var1, @RequestParam(value="parentOrgFilterType", required=false) Integer var2, @RequestParam(value="roleKeys", required=false) String var3);
}

