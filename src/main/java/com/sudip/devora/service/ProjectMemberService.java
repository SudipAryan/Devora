package com.sudip.devora.service;

import com.sudip.devora.dto.member.InviteMemberRequest;
import com.sudip.devora.dto.member.MemberResponse;
import com.sudip.devora.entity.ProjectMember;

import java.util.List;

public interface ProjectMemberService {

    List<ProjectMember> getProjectMembers(Long projectId, Long userId);

    MemberResponse inviteMember(Long projectId, InviteMemberRequest request, Long userId);

    ProjectMemberService updateMemberRole(Long projectId, Long memberId, InviteMemberRequest request, Long userId);

    MemberResponse deleteProjectMember(Long projectId, Long memberId, Long userId);
}
