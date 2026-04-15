// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.blocks;

import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import de.teamlapen.vampirism.player.hunter.skills.HunterSkills;
import de.teamlapen.vampirism.api.VReference;
import de.teamlapen.vampirism.entity.factions.FactionPlayerHandler;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import de.teamlapen.vampirism.VampirismMod;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;

public class BlockBloodPotionTable extends VampirismBlock
{
    private static final String regName = "blood_potion_table";
    
    public BlockBloodPotionTable() {
        super("blood_potion_table", Material.field_151573_f);
        this.func_149711_c(1.0f);
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (!worldIn.field_72995_K) {
            if (this.canUse(playerIn)) {
                playerIn.openGui((Object)VampirismMod.instance, 7, worldIn, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
            }
            else {
                playerIn.func_145747_a((ITextComponent)new TextComponentTranslation("tile.vampirism.blood_potion_table.cannot_use", new Object[0]));
            }
        }
        return true;
    }
    
    private boolean canUse(final EntityPlayer player) {
        final IPlayableFaction faction = FactionPlayerHandler.get(player).getCurrentFaction();
        return faction != null && faction.equals(VReference.HUNTER_FACTION) && faction.getPlayerCapability(player).getSkillHandler().isSkillEnabled(HunterSkills.blood_potion_table);
    }
}
