// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.traits;

import com.google.common.collect.ImmutableList;
import c4.conarm.lib.materials.PlatesMaterialStats;
import c4.conarm.lib.materials.CoreMaterialStats;
import java.util.List;
import c4.conarm.lib.armor.ArmorNBT;
import c4.conarm.common.armor.utils.ArmorTagUtil;
import slimeknights.tconstruct.library.utils.TagUtil;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.text.TextFormatting;

public class TraitAlien extends TraitProgressiveArmorStats
{
    protected static final int TICK_PER_STAT = 72;
    protected static final int DURABILITY_STEP = 1;
    protected static final float TOUGHNESS_STEP = 0.01f;
    protected static final float DEFENSE_STEP = 0.02f;
    
    public TraitAlien() {
        super("alien", TextFormatting.YELLOW);
    }
    
    @Override
    public void applyEffect(final NBTTagCompound rootCompound, final NBTTagCompound modifierTag) {
        if (!this.hasPool(rootCompound)) {
            final StatNBT data = new StatNBT();
            for (int statPoints = 800; statPoints > 0; --statPoints) {
                switch (TraitAlien.random.nextInt(3)) {
                    case 0: {
                        final StatNBT statNBT = data;
                        ++statNBT.durability;
                        break;
                    }
                    case 1: {
                        final StatNBT statNBT2 = data;
                        statNBT2.toughness += 0.01f;
                        break;
                    }
                    case 2: {
                        final StatNBT statNBT3 = data;
                        statNBT3.defense += 0.02f;
                        break;
                    }
                }
            }
            this.setPool(rootCompound, data);
        }
        super.applyEffect(rootCompound, modifierTag);
    }
    
    public void onArmorTick(final ItemStack armor, final World world, final EntityPlayer player) {
        if (player.field_70170_p.field_72995_K) {
            return;
        }
        if (player.field_70173_aa % 72 > 0) {
            return;
        }
        final NBTTagCompound root = TagUtil.getTagSafe(armor);
        final StatNBT pool = this.getPool(root);
        final StatNBT distributed = this.getBonus(root);
        final ArmorNBT data = ArmorTagUtil.getArmorStats(armor);
        if (player.field_70173_aa % 216 == 0) {
            if (distributed.defense < pool.defense) {
                final ArmorNBT armorNBT = data;
                armorNBT.defense += 0.02f;
                final StatNBT statNBT = distributed;
                statNBT.defense += 0.02f;
            }
        }
        else if (player.field_70173_aa % 144 == 0) {
            if (distributed.toughness < pool.toughness) {
                final ArmorNBT armorNBT2 = data;
                armorNBT2.toughness += 0.01f;
                final StatNBT statNBT2 = distributed;
                statNBT2.toughness += 0.01f;
            }
        }
        else if (distributed.durability < pool.durability) {
            final ArmorNBT armorNBT3 = data;
            ++armorNBT3.durability;
            final StatNBT statNBT3 = distributed;
            ++statNBT3.durability;
        }
        TagUtil.setToolTag(root, data.get());
        this.setBonus(root, distributed);
    }
    
    public List<String> getExtraInfo(final ItemStack tool, final NBTTagCompound modifierTag) {
        final StatNBT pool = this.getBonus(TagUtil.getTagSafe(tool));
        return (List<String>)ImmutableList.of((Object)CoreMaterialStats.formatDurability((float)pool.durability), (Object)CoreMaterialStats.formatDefense(pool.defense), (Object)PlatesMaterialStats.formatToughness(pool.toughness));
    }
}
