// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.integration.theoneprobe;

import net.minecraft.nbt.NBTTagCompound;
import vazkii.botania.api.subtile.SubTileEntity;
import vazkii.botania.api.subtile.SubTileFunctional;
import vazkii.botania.api.subtile.SubTileGenerating;
import vazkii.botania.common.block.tile.TileSpecialFlower;
import mcjty.theoneprobe.api.IProbeHitData;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import mcjty.theoneprobe.api.IProbeInfo;
import mcjty.theoneprobe.api.ProbeMode;
import mcjty.theoneprobe.api.IProbeInfoProvider;

public class TOPFlower implements IProbeInfoProvider
{
    public void addProbeInfo(final ProbeMode mode, final IProbeInfo probeInfo, final EntityPlayer player, final World world, final IBlockState blockState, final IProbeHitData data) {
        if (world.func_175625_s(data.getPos()) instanceof TileSpecialFlower) {
            final TileSpecialFlower f = (TileSpecialFlower)world.func_175625_s(data.getPos());
            final SubTileEntity se = f.getSubTile();
            final NBTTagCompound nbt = f.func_189517_E_();
            final NBTTagCompound n = nbt.func_74775_l("subTileCmp");
            if (se instanceof SubTileGenerating) {
                final SubTileGenerating sg = (SubTileGenerating)se;
                final int mana = n.func_74762_e("mana");
                probeInfo.text("Mana:" + mana + "/" + sg.getMaxMana());
            }
            else if (se instanceof SubTileFunctional) {
                final SubTileFunctional sg2 = (SubTileFunctional)se;
                final int mana = n.func_74762_e("mana");
                probeInfo.text("Mana:" + mana + "/" + sg2.getMaxMana());
            }
        }
    }
    
    public String getID() {
        return "extrabotany.flower";
    }
}
