package entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.Hibernate;

import java.util.Objects;

@Entity
@Table(name =  "failed_attempts")
@NoArgsConstructor
@Getter
@Setter
public class FailedAttempt {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "failed_attempts_id_seq")
    @SequenceGenerator(name = "failed_attempts_seq", sequenceName = "failed_attempts_id_seq", allocationSize = 1)
    @Column(name = "failed_attempts_id")
    private Long id;

    @Column(name = "x_param")
    private String xParam;
    @Column(name = "y_param")
    private String yParam;
    @Column(name = "r_param")
    private String rParam;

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
