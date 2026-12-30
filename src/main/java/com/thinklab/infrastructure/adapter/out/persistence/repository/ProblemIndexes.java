package com.thinklab.infrastructure.adapter.out.persistence.repository;

import com.mongodb.client.model.IndexModel;
import com.mongodb.client.model.IndexOptions;
import com.mongodb.client.model.Indexes;
import com.thinklab.kit.data.DeclaredIndexes;
import jakarta.inject.Singleton;

import java.util.List;

/** The indexes of the collection, which the kit creates at startup (kit ADR-012). One for each way the problems are looked for. */
@Singleton
public class ProblemIndexes implements DeclaredIndexes {

    @Override
    public String collection() {
        return ProblemMongoRepositoryAdapter.COLLECTION_NAME;
    }

    @Override
    public List<IndexModel> indexes() {
        return List.of(
                new IndexModel(Indexes.ascending("organisationId", "status", "priority"),
                        new IndexOptions().name("organisationId_1_status_1_priority_1")),
                new IndexModel(Indexes.ascending("organisationId", "assigneeId"), new IndexOptions().name("organisationId_1_assigneeId_1")),
                new IndexModel(Indexes.ascending("organisationId", "relatedIncidentIds"),
                        new IndexOptions().name("organisationId_1_relatedIncidentIds_1")),
                new IndexModel(Indexes.ascending("organisationId", "affectedAssetIds"),
                        new IndexOptions().name("organisationId_1_affectedAssetIds_1")),
                ProblemMongoRepositoryAdapter.NEWEST_FIRST.index("organisationId"));
    }
}
