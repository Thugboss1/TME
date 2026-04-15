// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.minimap;

import xaero.common.effect.Effects;
import net.minecraft.client.Minecraft;
import xaero.common.interfaces.Interface;
import xaero.common.IXaeroMinimap;
import xaero.common.XaeroMinimapSession;
import xaero.common.interfaces.InterfaceInstance;

public class MinimapInterfaceInstance extends InterfaceInstance
{
    private XaeroMinimapSession minimapSession;
    private IXaeroMinimap modMain;
    
    public MinimapInterfaceInstance(final MinimapInterface inter, final IXaeroMinimap modMain, final XaeroMinimapSession minimapSession) {
        super(inter);
        this.minimapSession = minimapSession;
        this.modMain = modMain;
    }
    
    @Override
    public void render(final int width, final int height, final double scale, final float partial) {
        final Minecraft mc = Minecraft.func_71410_x();
        if (mc.field_71439_g.func_70644_a(Effects.NO_MINIMAP) || mc.field_71439_g.func_70644_a(Effects.NO_MINIMAP_BENEFICIAL) || mc.field_71439_g.func_70644_a(Effects.NO_MINIMAP_HARMFUL)) {
            return;
        }
        this.minimapSession.getMinimapProcessor().onRender(this.inter.getX(), this.inter.getY(), width, height, (int)scale, this.getInterfaceWidth(scale), this.getW(scale), partial);
        super.render(width, height, scale, partial);
    }
    
    @Override
    public int getW(final double scale) {
        return (int)(this.getInterfaceWidth(scale) * this.modMain.getSettings().getMinimapScale(scale) / scale);
    }
    
    @Override
    public int getH(final double scale) {
        return this.getW(scale);
    }
    
    @Override
    public int getWC(final double scale) {
        return this.getW(scale);
    }
    
    @Override
    public int getHC(final double scale) {
        return this.getH(scale);
    }
    
    @Override
    public int getW0(final double scale) {
        return this.getW(scale);
    }
    
    @Override
    public int getH0(final double scale) {
        return this.getH(scale);
    }
    
    public int getInterfaceWidth(final double scale) {
        return this.minimapSession.getMinimapProcessor().getMinimapSize(scale) / 2 + 18;
    }
    
    @Override
    public int getSize(final double scale) {
        final int w = this.getInterfaceWidth(scale);
        return w * w;
    }
}
