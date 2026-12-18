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
@Table(name = "point_metrics")
@NoArgsConstructor
@Getter
@Setter
@EntityListeners(AuditingEntityListener.class)
public class PointMetric {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "point_metrics_id_seq")
    @SequenceGenerator(name = "point_metrics_id_seq", sequenceName = "point_metrics_id_seq", allocationSize = 1)
    private Long id;

    @Column(name = "metric_key")
    private String metricKey;
    @Column(name = "metric_val")
    private String metricVal;

    @Embedded
    private BaseEntity baseEntity = new BaseEntity();

    @Override
    public boolean equals(Object o){
        if (this==o) return  true;
        if (o==null || Hibernate.getClass(this)!=Hibernate.getClass((o))) return  false;
        PointMetric pointMetric = (PointMetric) o;
        return Objects.equals(id, pointMetric.id);
    }

    @Override
    public int hashCode(){
        return getClass().hashCode();
    }
}
