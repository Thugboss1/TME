// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.block;

import java.util.Arrays;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import java.util.List;

public class ItemBlockTinyPotato extends ItemBlockMod
{
    private static final List<String> TYPOS;
    private static final String[] NOT_MY_NAME;
    private static final String TAG_TICKS = "notMyNameTicks";
    
    public ItemBlockTinyPotato(final Block block) {
        super(block);
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity e, final int t, final boolean idunno) {
        if (!world.field_72995_K && e instanceof EntityPlayer && e.field_70173_aa % 30 == 0 && ItemBlockTinyPotato.TYPOS.contains(stack.func_82833_r().toLowerCase())) {
            final EntityPlayer player = (EntityPlayer)e;
            final int ticks = ItemNBTHelper.getInt(stack, "notMyNameTicks", 0);
            if (ticks < ItemBlockTinyPotato.NOT_MY_NAME.length) {
                player.func_145747_a((ITextComponent)new TextComponentString(TextFormatting.RED + ItemBlockTinyPotato.NOT_MY_NAME[ticks]));
                ItemNBTHelper.setInt(stack, "notMyNameTicks", ticks + 1);
            }
        }
    }
    
    static {
        TYPOS = Arrays.asList("vaskii", "vazki", "voskii", "vazkkii", "vazkki", "vazzki", "vaskki", "vozkii", "vazkil", "vaskil", "vazkill", "vaskill", "vaski");
        NOT_MY_NAME = new String[] { "Six letter word just to get me along", "It's a intricacy and I'm coding on my mod and I,", "I keep fixin', and keepin' it together", "People around gotta find something to play now", "Holding back, every mod's the same", "Don't wanna be a loser", "Listen to me, oh no, I don't break anything at all", "But with nothing to consider they forget my name", "'ame, 'ame, 'ame", "They call me Vaskii", "They call me Vazki", "They call me Voskii", "They call me Vazkki", "That's not my name", "That's not my name", "That's not my name", "That's not my name" };
    }
}
