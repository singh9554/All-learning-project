package com.cfs.mapping.Repository;

import com.cfs.mapping.Entity.Laptop;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LaptopRepo extends JpaRepository<Laptop, Long> {
}
