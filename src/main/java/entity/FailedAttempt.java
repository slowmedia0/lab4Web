package entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.Hibernate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.util.Objects;

@Entity
@Table(name =  "failed_attempts")
@NoArgsConstructor
@Getter
@Setter
@EntityListeners(AuditingEntityListener.class)
public class FailedAttempt {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "failed_attempts_id_seq")
    @SequenceGenerator(name = "failed_attempts_id_seq", sequenceName = "failed_attempts_id_seq", allocationSize = 1)
    private Long id;

    @Column(name = "x_param")
    private String paramX;
    @Column(name = "y_param")
    private String paramY;
    @Column(name = "r_param")
    private String paramR;

    @Embedded
    private BaseEntity baseEntity = new BaseEntity();

    @Override
    public boolean equals(Object o){
        if (o==null || Hibernate.getClass(this)!=Hibernate.getClass(o)) return false;
        FailedAttempt failedAttempt = (FailedAttempt) o;
        return Objects.equals(id, failedAttempt.id);
    }

    @Override
    public int hashCode(){
        return getClass().hashCode();
    }
}
