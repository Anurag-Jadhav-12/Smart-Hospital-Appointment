package com.hack.platform.team;

import com.hack.platform.common.IdGeneratorService;
import com.hack.platform.team.dto.MemberDto;
import com.hack.platform.team.dto.RegisterTeamRequest;
import com.hack.platform.team.dto.RegisterTeamResponse;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TeamService {
  private final TeamRepository teamRepository;
  private final TeamMemberRepository teamMemberRepository;
  private final IdGeneratorService idGeneratorService;

  public TeamService(
      TeamRepository teamRepository,
      TeamMemberRepository teamMemberRepository,
      IdGeneratorService idGeneratorService
  ) {
    this.teamRepository = teamRepository;
    this.teamMemberRepository = teamMemberRepository;
    this.idGeneratorService = idGeneratorService;
  }

  private String nextTeamId() {
    return idGeneratorService.next("TEAM", "TEAM", 6);
  }

  @Transactional
  public RegisterTeamResponse register(RegisterTeamRequest req) {
    int memberCount = 1;
    if (req.getMembers() != null) memberCount += req.getMembers().size();
    if (memberCount > 4) throw new IllegalArgumentException("Max 4 members allowed (including leader)");

    String teamId = nextTeamId();

    Team team = new Team();
    team.setTeamId(teamId);
    team.setTeamName(req.getTeamName().trim());
    team.setLeaderName(req.getLeader().getName().trim());
    team.setLeaderEmail(req.getLeader().getEmail().toLowerCase().trim());
    team.setLeaderPhone(req.getLeader().getPhone());

    teamRepository.save(team);

    TeamMember leader = new TeamMember();
    leader.setTeam(team);
    leader.setName(req.getLeader().getName().trim());
    leader.setEmail(req.getLeader().getEmail().toLowerCase().trim());
    leader.setPhone(req.getLeader().getPhone());
    leader.setLeader(true);
    teamMemberRepository.save(leader);

    List<MemberDto> members = req.getMembers();
    if (members != null) {
      for (MemberDto m : members) {
        TeamMember mem = new TeamMember();
        mem.setTeam(team);
        mem.setName(m.getName().trim());
        mem.setEmail(m.getEmail().toLowerCase().trim());
        mem.setPhone(m.getPhone());
        mem.setLeader(false);
        teamMemberRepository.save(mem);
      }
    }

    return new RegisterTeamResponse(teamId);
  }
}