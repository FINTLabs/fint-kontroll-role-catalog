package no.fintlabs.role;

import io.micrometer.tracing.Tracer;
import no.fintlabs.ProblemDetailFactory;
import no.fintlabs.RequestBodyLogging;
import no.fintlabs.member.Member;
import no.fintlabs.member.MemberResponseFactory;
import no.fintlabs.membership.MembershipRepository;
import no.fintlabs.membership.MembershipService;
import no.fintlabs.opa.AuthorizationClient;
import no.fintlabs.roleCatalogMembership.RoleCatalogMembershipPublishingComponent;
import no.fintlabs.roleCatalogRole.RoleCatalogPublishingComponent;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(RoleController.class)
public class RoleControllerTest {

    @MockitoBean
    private RoleService roleServiceMock;

    @MockitoBean
    private MemberResponseFactory memberResponseFactory;

    @MockitoBean
    private AuthorizationClient authorizationClient;

    @MockitoBean
    private MembershipRepository membershipRepository;

    @MockitoBean
    private MembershipService membershipService;

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private Tracer tracer;

    @MockitoBean
    private ProblemDetailFactory problemDetailFactory;

    @MockitoBean
    private RequestBodyLogging requestBodyLogging;

    @MockitoBean
    private RoleCatalogMembershipPublishingComponent roleCatalogMembershipPublishingComponent;

    @MockitoBean
    private RoleCatalogPublishingComponent roleCatalogPublishingComponent;

    @Test
    void shouldGetMembersByRoleId() throws Exception {
        List<Member> members = List.of(Member.builder().id(1L).build());

        when(membershipRepository.getMembersByRoleId(anyLong(), anyString(), isA(Pageable.class)))
                .thenReturn(new PageImpl<>(members));

        mockMvc.perform(get("/api/roles/1/members")
                                .with(jwt())
                                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isNotEmpty())
                .andExpect(jsonPath("$.members").isNotEmpty())
                .andExpect(jsonPath("$.members[0].id").value(1L));
    }
}
