package org.example.backend.repository;

import org.example.entity.Major;

import java.util.List;

public interface IMajorRepository {
    List<Major> findMajorAll();

    boolean checkIdMajorExists(int id);
}
