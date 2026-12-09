package com.ditto.example.spring.quickstart;

import com.ditto.java.Ditto;
import com.ditto.java.DittoConfig;
import com.ditto.java.DittoFactory;
import com.ditto.java.DittoPresenceGraph;
import com.ditto.java.DittoPeer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PresenceDeserializationTest {

    @Test
    void presenceGraphDeserializesForSmallPeer(@TempDir Path tempDir) {
        DittoConfig config = new DittoConfig.Builder(UUID.randomUUID().toString())
                .persistenceDirectory(tempDir.toString())
                .build();
        Ditto ditto = DittoFactory.create(config);

        try {
            DittoPresenceGraph graph = ditto.getPresence().getGraph();
            DittoPeer localPeer = graph.getLocalPeer();

            assertFalse(localPeer.getDeviceName().isBlank(), "Local device name should be populated");
            assertFalse(localPeer.getPeerKey().isBlank(), "Local peer key should be populated");
            assertTrue(graph.getRemotePeers().isEmpty(), "A new peer should have no remote peers");
        } finally {
            ditto.close();
        }
    }
}
