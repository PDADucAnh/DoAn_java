package com.example.linhkien_store.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Generated;

@Entity
@Table(name = "roles")
public class Role {
  @Id
  private Long roleId;
  
  private String roleName;
  
  @Generated
  public void setRoleId(Long roleId) {
    this.roleId = roleId;
  }
  
  @Generated
  public void setRoleName(String roleName) {
    this.roleName = roleName;
  }
  
  @Generated
  public boolean equals(Object o) {
    if (o == this)
      return true; 
    if (!(o instanceof com.example.linhkien_store.entity.Role))
      return false; 
    com.example.linhkien_store.entity.Role other = (com.example.linhkien_store.entity.Role)o;
    if (!other.canEqual(this))
      return false; 
    Object this$roleId = getRoleId(), other$roleId = other.getRoleId();
    if ((this$roleId == null) ? (other$roleId != null) : !this$roleId.equals(other$roleId))
      return false; 
    Object this$roleName = getRoleName(), other$roleName = other.getRoleName();
    return !((this$roleName == null) ? (other$roleName != null) : !this$roleName.equals(other$roleName));
  }
  
  @Generated
  protected boolean canEqual(Object other) {
    return other instanceof com.example.linhkien_store.entity.Role;
  }
  
  @Generated
  public int hashCode() {
    int PRIME = 59;
    int result = 1;
    Object $roleId = getRoleId();
    result = result * 59 + (($roleId == null) ? 43 : $roleId.hashCode());
    Object $roleName = getRoleName();
    return result * 59 + (($roleName == null) ? 43 : $roleName.hashCode());
  }
  
  @Generated
  public String toString() {
    return "Role(roleId=" + getRoleId() + ", roleName=" + getRoleName() + ")";
  }
  
  @Generated
  public Role() {}
  
  @Generated
  public Role(Long roleId, String roleName) {
    this.roleId = roleId;
    this.roleName = roleName;
  }
  
  @Generated
  public Long getRoleId() {
    return this.roleId;
  }
  
  @Generated
  public String getRoleName() {
    return this.roleName;
  }
}
