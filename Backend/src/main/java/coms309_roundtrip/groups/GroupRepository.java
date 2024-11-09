package coms309_roundtrip.groups;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface GroupRepository extends JpaRepository<Group, Long> {
}

