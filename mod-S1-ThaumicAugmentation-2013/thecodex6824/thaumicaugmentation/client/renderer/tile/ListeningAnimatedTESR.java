// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.renderer.tile;

import net.minecraftforge.common.animation.Event;
import net.minecraftforge.client.model.animation.AnimationTESR;
import thecodex6824.thaumicaugmentation.common.tile.trait.IAnimatedTile;
import net.minecraft.tileentity.TileEntity;

public class ListeningAnimatedTESR<TE extends TileEntity & IAnimatedTile> extends AnimationTESR<TE>
{
    public void handleEvents(final TE te, final float time, final Iterable<Event> pastEvents) {
        te.handleEvents(time, pastEvents);
    }
}
