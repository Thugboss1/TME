// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.integration.oc;

import li.cil.oc.api.network.Environment;
import li.cil.oc.api.network.Component;
import li.cil.oc.api.internal.Database;
import li.cil.oc.api.network.Node;

public class OcDatabase
{
    public static Database getDatabase(final Node node, final String address) {
        final Node dbNode = node.network().node(address);
        if (!(dbNode instanceof Component)) {
            throw new IllegalArgumentException("no such component");
        }
        final Environment db = dbNode.host();
        if (db instanceof Database) {
            return (Database)db;
        }
        throw new IllegalArgumentException("not a database");
    }
}
