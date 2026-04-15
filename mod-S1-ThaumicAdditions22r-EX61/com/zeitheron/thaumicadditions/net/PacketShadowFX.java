// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.net;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Random;
import com.zeitheron.hammercore.utils.color.ColorHelper;
import thaumcraft.client.fx.FXDispatcher;
import net.minecraft.util.math.Vec3d;
import io.netty.util.internal.ThreadLocalRandom;
import net.minecraft.util.math.BlockPos;
import com.zeitheron.hammercore.net.PacketContext;
import net.minecraft.nbt.NBTTagCompound;
import com.zeitheron.thaumicadditions.tiles.TileShadowEnchanter;
import com.zeitheron.hammercore.net.IPacket;

public class PacketShadowFX implements IPacket
{
    private long pos;
    private int color;
    
    public static PacketShadowFX create(final TileShadowEnchanter tile, final int color) {
        final PacketShadowFX fx = new PacketShadowFX();
        fx.pos = tile.func_174877_v().func_177986_g();
        fx.color = color;
        return fx;
    }
    
    public void writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74772_a("p", this.pos);
        nbt.func_74768_a("c", this.color);
    }
    
    public void readFromNBT(final NBTTagCompound nbt) {
        this.pos = nbt.func_74763_f("p");
        this.color = nbt.func_74762_e("c");
    }
    
    @SideOnly(Side.CLIENT)
    public void executeOnClient2(final PacketContext net) {
        final BlockPos pos = BlockPos.func_177969_a(this.pos);
        final Random rand = (Random)ThreadLocalRandom.current();
        final Vec3d center = new Vec3d((double)(pos.func_177958_n() + 0.5f), (double)(pos.func_177956_o() + 1.0f), (double)(pos.func_177952_p() + 0.5f));
        final Vec3d point = center.func_72441_c((double)((rand.nextFloat() - rand.nextFloat()) * 0.5f), (double)((rand.nextFloat() - rand.nextFloat()) * 0.75f), (double)((rand.nextFloat() - rand.nextFloat()) * 0.5f));
        final Vec3d move = center.func_178788_d(point).func_186678_a(0.05);
        FXDispatcher.INSTANCE.drawWispyMotes(point.field_72450_a, point.field_72448_b, point.field_72449_c, move.field_72450_a, move.field_72448_b, move.field_72449_c, 40, ColorHelper.getRed(this.color), ColorHelper.getGreen(this.color), ColorHelper.getBlue(this.color), 0.001f);
    }
}
