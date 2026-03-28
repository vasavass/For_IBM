package model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "tickets")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(length = 100 ,nullable = false)
    private String title;
    @Column(columnDefinition = "TEXT" , nullable = false )
    private String summary;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false  )
    private Category category;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false )
    private Priority priority;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "comment_id", referencedColumnName = "id")
    private Comment comment;

}
