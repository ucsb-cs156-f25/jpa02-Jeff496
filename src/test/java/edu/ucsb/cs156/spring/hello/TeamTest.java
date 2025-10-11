package edu.ucsb.cs156.spring.hello;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TeamTest {

    Team team;
    Team team1;
    Team teamSameName;
    Team teamSameMembers;
    Team teamDiff;
    Developer dev;

    @BeforeEach
    public void setup() {
        team = new Team("test-team");
        team1 = new Team("test-team");
        teamSameName = new Team("test-team");
        teamSameMembers = new Team("other-team");
        teamDiff = new Team("other-team");
        team.addMember("alice");
        teamSameName.addMember("alice");
        teamSameMembers.addMember("alice");
        teamDiff.addMember("bob");
    }

    @Test
    public void getName_returns_correct_name() {
       assert(team.getName().equals("test-team"));
    }

    @Test
    public void toString_returns_correct_string() {
       assertEquals("Team(name=test-team, members=[alice])", team.toString());
    }

    // TODO: Add additional tests as needed to get to 100% jacoco line coverage, and
    // 100% mutation coverage (all mutants timed out or killed)

    @Test
    public void sameObject() {
        assert(team.equals(team));
    }

    @Test
    public void differentClass() {
        assertEquals(team.equals(dev), false);
    }

    @Test
    public void nameTrueMembersTrue() {
        assertEquals(true, team.equals(teamSameName));
    }


    @Test
    public void nameTrueMembersFalse() {
        Team t = new Team("test-team");
        t.addMember("bob");
        assertEquals(false, team.equals(t));
    }

    @Test
    public void nameFalseMembersTrue() {
        Team t = new Team("other-team");
        t.addMember("alice");
        assertEquals(false, team.equals(t));
    }

    @Test
    public void nameFalseMembersFalse() {
        Team t = new Team("other-team");
        t.addMember("bob");
        assertEquals(false, team.equals(t));
    }

    @Test
    public void differentHashCode() {
        Team t = new Team("test-team");
        int result = t.hashCode();
        int expectedResult = -1226298695;
        assertEquals(expectedResult, result);
    }

}
