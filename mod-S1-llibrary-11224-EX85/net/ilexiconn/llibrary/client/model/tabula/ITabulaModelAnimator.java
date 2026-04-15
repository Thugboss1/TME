// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.model.tabula;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.Entity;

@SideOnly(Side.CLIENT)
@FunctionalInterface
public interface ITabulaModelAnimator<T extends Entity>
{
    void setRotationAngles(final TabulaModel p0, final T p1, final float p2, final float p3, final float p4, final float p5, final float p6, final float p7);
}
