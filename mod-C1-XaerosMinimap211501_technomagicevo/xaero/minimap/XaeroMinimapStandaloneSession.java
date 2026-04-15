// 
// Decompiled by Procyon v0.6.0
// 

package xaero.minimap;

import java.io.IOException;
import xaero.minimap.controls.MinimapControlsHandler;
import xaero.common.IXaeroMinimap;
import xaero.common.XaeroMinimapSession;

public class XaeroMinimapStandaloneSession extends XaeroMinimapSession
{
    public XaeroMinimapStandaloneSession(final IXaeroMinimap modMain) {
        super(modMain);
    }
    
    @Override
    public void init() throws IOException {
        super.init();
        this.controls = new MinimapControlsHandler(this.modMain, this);
    }
}
