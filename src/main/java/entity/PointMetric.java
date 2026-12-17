package entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.Hibernate;

import java.util.Objects;

@Entity
@Table(name = "points_metrics")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
@Setter
public class PointMetric {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "points_metrics_id_seq")
    @SequenceGenerator(name = "points_metrics_id_seq", sequenceName = "points_metrics_id_seq", allocationSize = 50)
    @Column(name = "points_metrics_id")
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
