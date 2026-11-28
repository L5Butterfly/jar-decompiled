/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.cloud.openfeign.FeignClient
 *  org.springframework.web.bind.annotation.GetMapping
 *  org.springframework.web.bind.annotation.RequestParam
 */
package com.ghidri.gheron.bpmorg.feign;

import com.ghidri.gheron.bpmorg.dto.impl.BpmUserDTO;
import com.ghidri.gheron.bpmorg.util.BpmApiResponse;
import java.util.Collection;
import java.util.List;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(contextId="remoteBpmUserService", value="gheron-bpm-org-service")
public interface RemoteBpmUserService {
    @GetMapping(value={"/innerEndpoint/userApi/getByUserId"}, produces={"application/json"})
    public BpmApiResponse<BpmUserDTO> getUserById(@RequestParam(value="userId") String var1);

    @GetMapping(value={"/innerEndpoint/userApi/getByUserIds"}, produces={"application/json"})
    public BpmApiResponse<List<BpmUserDTO>> getByUserIds(@RequestParam(value="userIds") Collection<String> var1);

    @GetMapping(value={"/innerEndpoint/userApi/getByUsername"}, produces={"application/json"})
    public BpmApiResponse<BpmUserDTO> getUserByUsername(@RequestParam(value="username") String var1);

    @GetMapping(value={"/innerEndpoint/userApi/getByUsernames"}, produces={"application/json"})
    public BpmApiResponse<List<BpmUserDTO>> getByUsernames(@RequestParam(value="username") Collection<String> var1);

    @GetMapping(value={"/innerEndpoint/userApi/getByGroupTypeAndGroupIds"}, produces={"application/json"})
    public BpmApiResponse<List<BpmUserDTO>> getByGroupTypeAndGroupIds(@RequestParam(value="groupType") String var1, @RequestParam(value="groupIds") Collection<String> var2);
}

