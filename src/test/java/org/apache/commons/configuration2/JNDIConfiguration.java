package org.apache.commons.configuration2;

// Made-up stand-in for the commons-configuration gadget type, to verify
// [databind#2462] blocking without adding the real dependency
public class JNDIConfiguration {
    public JNDIConfiguration(String prefix) {
        throw new Error("Wrong!");
    }
}
