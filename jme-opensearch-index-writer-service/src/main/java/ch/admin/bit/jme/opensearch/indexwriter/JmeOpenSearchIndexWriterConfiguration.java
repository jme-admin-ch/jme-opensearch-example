package ch.admin.bit.jme.opensearch.indexwriter;

import ch.admin.bit.jeap.messaging.annotations.JeapMessageConsumerContract;
import ch.admin.bit.jeap.messaging.annotations.JeapMessageConsumerContractsByTemplates;
import ch.admin.bit.jeap.messaging.annotations.JeapMessageProducerContract;
import ch.admin.bit.jeap.opensearch.command.delete.DeleteSearchItemCommand;
import ch.admin.bit.jeap.opensearch.command.upsert.UpsertSearchItemCommand;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.ComponentScan;

// The maintenance upsert/delete command topics are specific to this service instance (see
// jme-opensearch-index-writer-service/src/main/resources/application-local.yml); the literal topic names below
// must match jeap.opensearch.indexwriter.maintenance.upsert-command-topic / delete-command-topic exactly.
@AutoConfiguration
@ComponentScan
@JeapMessageConsumerContractsByTemplates
@JeapMessageProducerContract(value = UpsertSearchItemCommand.TypeRef.class, topic = "jme-upsert-search-item-command")
@JeapMessageConsumerContract(value = UpsertSearchItemCommand.TypeRef.class, topic = "jme-upsert-search-item-command")
@JeapMessageProducerContract(value = DeleteSearchItemCommand.TypeRef.class, topic = "jme-delete-search-item-command")
@JeapMessageConsumerContract(value = DeleteSearchItemCommand.TypeRef.class, topic = "jme-delete-search-item-command")
public class JmeOpenSearchIndexWriterConfiguration {
}
