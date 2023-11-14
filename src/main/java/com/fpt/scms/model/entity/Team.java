package com.fpt.scms.model.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "team")
public class Team {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "team_id")
    private Long teamId;

    @Column(name = "team_name", length = 50)
    private String teamName;

    @ManyToOne
    @JoinColumn(name = "class_id", referencedColumnName = "class_id")
    private Class classEntity;

    @ManyToOne
    @JoinColumn(name = "project_id", referencedColumnName = "project_id" )
    @JsonBackReference
    private Project project;

    @ManyToOne
    @JoinColumn(name = "check_list_id", referencedColumnName = "check_list_id")
    private CheckList checkList;

    @Column(name = "gitlab_url", length = 255)
    private String gitlabUrl;

    @Column(name = "document_url_1")
    private String documentUrl1;

    @Column(name = "document_url_2")
    private String documentUrl2;

    @Column(name = "document_url_3")
    private String documentUrl3;

    @Column(name = "document_url_4")
    private String documentUrl4;

    @Column(name = "document_url_5")
    private String documentUrl5;

    @Column(name = "status")
    private String status;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "use_technology")
    private String technology;

    @OneToMany(mappedBy = "teamId")
    @JsonManagedReference("class-user-team")
    private Set<ClassUser> classUsers;
    @OneToMany(mappedBy = "team")
    @JsonManagedReference("projectBacklog-team")
    private Set<ProjectBacklog> projectBacklogs;
}
