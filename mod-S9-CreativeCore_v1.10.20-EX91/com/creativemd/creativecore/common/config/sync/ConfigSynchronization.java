// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.config.sync;

import net.minecraftforge.fml.relauncher.Side;

public enum ConfigSynchronization
{
    CLIENT {
        @Override
        public boolean useFolder(final boolean forceSynchronization, final Side side) {
            if (forceSynchronization) {
                return side.isServer();
            }
            return side.isClient();
        }
        
        @Override
        public boolean useValue(final boolean forceSynchronization, final Side side) {
            if (forceSynchronization) {
                return side.isServer();
            }
            return side.isClient();
        }
    }, 
    UNIVERSAL {
        @Override
        public boolean useFolder(final boolean forceSynchronization, final Side side) {
            return true;
        }
        
        @Override
        public boolean useValue(final boolean forceSynchronization, final Side side) {
            return side.isServer();
        }
    }, 
    SERVER {
        @Override
        public boolean useFolder(final boolean forceSynchronization, final Side side) {
            return side.isServer();
        }
        
        @Override
        public boolean useValue(final boolean forceSynchronization, final Side side) {
            return side.isServer();
        }
    };
    
    public abstract boolean useFolder(final boolean p0, final Side p1);
    
    public abstract boolean useValue(final boolean p0, final Side p1);
}
