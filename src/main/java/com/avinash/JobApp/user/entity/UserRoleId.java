package com.avinash.JobApp.user.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class UserRoleId implements Serializable {
	
	private static final long serialVersionUID = 1L;

	@Column(name = "user_id")
	private Long userId;

	@Column(name = "role_id")
	private Short roleId;

	protected UserRoleId() {
	}

	public UserRoleId(Long userId, Short roleId) {
		this.userId = userId;
		this.roleId = roleId;
	}

	public Long getUserId() {
		return userId;
	}

	public Short getRoleId() {
		return roleId;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (!(o instanceof UserRoleId))
			return false;
		UserRoleId that = (UserRoleId) o;
		return userId.equals(that.userId) && roleId.equals(that.roleId);
	}

	@Override
	public int hashCode() {
		return java.util.Objects.hash(userId, roleId);
	}
}