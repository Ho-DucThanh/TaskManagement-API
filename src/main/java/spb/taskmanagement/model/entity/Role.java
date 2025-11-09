package spb.taskmanagement.model.entity;

import jakarta.persistence.*;
import lombok.*;
import spb.taskmanagement.model.Enum.Role_Name;

import java.util.List;

@Entity
@Table(name = "roles")
@Getter
@Setter
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Enumerated(EnumType.STRING)
    @Column(name = "role_name", nullable = false, unique = true)
    private Role_Name roleName;

//  Các user có role này
    @OneToMany(mappedBy = "role", fetch = FetchType.LAZY)
    private List<UserRole> userRoles;
}
