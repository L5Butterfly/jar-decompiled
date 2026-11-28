/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 *  io.swagger.annotations.ApiModelProperty
 */
package com.ghidri.gheron.bpmorg.dto.impl;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;

@ApiModel(description="用户信息")
public class BpmUserDTO
implements Serializable {
    private static final long serialVersionUID = -4621648636129424921L;
    @ApiModelProperty(value="用户ID")
    protected String userId;
    @ApiModelProperty(value="账户")
    protected String username;
    @ApiModelProperty(value="姓名")
    protected String fullName;
    @ApiModelProperty(value="电子邮箱")
    protected String email;
    @ApiModelProperty(value="手机号码")
    protected String mobile;
    @ApiModelProperty(value="地址")
    protected String address;
    @ApiModelProperty(value="性别：男，女，未知")
    protected String sex;
    @ApiModelProperty(value="用户头像")
    protected String photo;
    @ApiModelProperty(value="微信号")
    protected String weixin;
    @ApiModelProperty(value="状态(0:禁用，1正常)")
    protected Integer status;
    @ApiModelProperty(value="openID")
    protected String openid;
    @ApiModelProperty(value="签名")
    protected String signature;
    @ApiModelProperty(value="主帐户ID")
    protected String bossUserId;

    public String getUserId() {
        return this.userId;
    }

    public String getUsername() {
        return this.username;
    }

    public String getFullName() {
        return this.fullName;
    }

    public String getEmail() {
        return this.email;
    }

    public String getMobile() {
        return this.mobile;
    }

    public String getAddress() {
        return this.address;
    }

    public String getSex() {
        return this.sex;
    }

    public String getPhoto() {
        return this.photo;
    }

    public String getWeixin() {
        return this.weixin;
    }

    public Integer getStatus() {
        return this.status;
    }

    public String getOpenid() {
        return this.openid;
    }

    public String getSignature() {
        return this.signature;
    }

    public String getBossUserId() {
        return this.bossUserId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public void setWeixin(String weixin) {
        this.weixin = weixin;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public void setOpenid(String openid) {
        this.openid = openid;
    }

    public void setSignature(String signature) {
        this.signature = signature;
    }

    public void setBossUserId(String bossUserId) {
        this.bossUserId = bossUserId;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof BpmUserDTO)) {
            return false;
        }
        BpmUserDTO other = (BpmUserDTO)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Integer this$status = this.getStatus();
        Integer other$status = other.getStatus();
        if (this$status == null ? other$status != null : !((Object)this$status).equals(other$status)) {
            return false;
        }
        String this$userId = this.getUserId();
        String other$userId = other.getUserId();
        if (this$userId == null ? other$userId != null : !this$userId.equals(other$userId)) {
            return false;
        }
        String this$username = this.getUsername();
        String other$username = other.getUsername();
        if (this$username == null ? other$username != null : !this$username.equals(other$username)) {
            return false;
        }
        String this$fullName = this.getFullName();
        String other$fullName = other.getFullName();
        if (this$fullName == null ? other$fullName != null : !this$fullName.equals(other$fullName)) {
            return false;
        }
        String this$email = this.getEmail();
        String other$email = other.getEmail();
        if (this$email == null ? other$email != null : !this$email.equals(other$email)) {
            return false;
        }
        String this$mobile = this.getMobile();
        String other$mobile = other.getMobile();
        if (this$mobile == null ? other$mobile != null : !this$mobile.equals(other$mobile)) {
            return false;
        }
        String this$address = this.getAddress();
        String other$address = other.getAddress();
        if (this$address == null ? other$address != null : !this$address.equals(other$address)) {
            return false;
        }
        String this$sex = this.getSex();
        String other$sex = other.getSex();
        if (this$sex == null ? other$sex != null : !this$sex.equals(other$sex)) {
            return false;
        }
        String this$photo = this.getPhoto();
        String other$photo = other.getPhoto();
        if (this$photo == null ? other$photo != null : !this$photo.equals(other$photo)) {
            return false;
        }
        String this$weixin = this.getWeixin();
        String other$weixin = other.getWeixin();
        if (this$weixin == null ? other$weixin != null : !this$weixin.equals(other$weixin)) {
            return false;
        }
        String this$openid = this.getOpenid();
        String other$openid = other.getOpenid();
        if (this$openid == null ? other$openid != null : !this$openid.equals(other$openid)) {
            return false;
        }
        String this$signature = this.getSignature();
        String other$signature = other.getSignature();
        if (this$signature == null ? other$signature != null : !this$signature.equals(other$signature)) {
            return false;
        }
        String this$bossUserId = this.getBossUserId();
        String other$bossUserId = other.getBossUserId();
        return !(this$bossUserId == null ? other$bossUserId != null : !this$bossUserId.equals(other$bossUserId));
    }

    protected boolean canEqual(Object other) {
        return other instanceof BpmUserDTO;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Integer $status = this.getStatus();
        result = result * 59 + ($status == null ? 43 : ((Object)$status).hashCode());
        String $userId = this.getUserId();
        result = result * 59 + ($userId == null ? 43 : $userId.hashCode());
        String $username = this.getUsername();
        result = result * 59 + ($username == null ? 43 : $username.hashCode());
        String $fullName = this.getFullName();
        result = result * 59 + ($fullName == null ? 43 : $fullName.hashCode());
        String $email = this.getEmail();
        result = result * 59 + ($email == null ? 43 : $email.hashCode());
        String $mobile = this.getMobile();
        result = result * 59 + ($mobile == null ? 43 : $mobile.hashCode());
        String $address = this.getAddress();
        result = result * 59 + ($address == null ? 43 : $address.hashCode());
        String $sex = this.getSex();
        result = result * 59 + ($sex == null ? 43 : $sex.hashCode());
        String $photo = this.getPhoto();
        result = result * 59 + ($photo == null ? 43 : $photo.hashCode());
        String $weixin = this.getWeixin();
        result = result * 59 + ($weixin == null ? 43 : $weixin.hashCode());
        String $openid = this.getOpenid();
        result = result * 59 + ($openid == null ? 43 : $openid.hashCode());
        String $signature = this.getSignature();
        result = result * 59 + ($signature == null ? 43 : $signature.hashCode());
        String $bossUserId = this.getBossUserId();
        result = result * 59 + ($bossUserId == null ? 43 : $bossUserId.hashCode());
        return result;
    }

    public String toString() {
        return "BpmUserDTO(userId=" + this.getUserId() + ", username=" + this.getUsername() + ", fullName=" + this.getFullName() + ", email=" + this.getEmail() + ", mobile=" + this.getMobile() + ", address=" + this.getAddress() + ", sex=" + this.getSex() + ", photo=" + this.getPhoto() + ", weixin=" + this.getWeixin() + ", status=" + this.getStatus() + ", openid=" + this.getOpenid() + ", signature=" + this.getSignature() + ", bossUserId=" + this.getBossUserId() + ")";
    }
}

