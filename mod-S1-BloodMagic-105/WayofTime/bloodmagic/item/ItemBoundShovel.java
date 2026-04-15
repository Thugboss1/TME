// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item;

import com.google.common.collect.Sets;
import net.minecraft.init.Blocks;
import java.util.function.Consumer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import WayofTime.bloodmagic.client.mesh.CustomMeshDefinitionActivatable;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.inventory.EntityEquipmentSlot;
import WayofTime.bloodmagic.util.ItemStackWrapper;
import net.minecraft.entity.Entity;
import WayofTime.bloodmagic.core.data.SoulTicket;
import WayofTime.bloodmagic.util.helper.NetworkHelper;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraft.block.material.Material;
import com.google.common.collect.HashMultiset;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Enchantments;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import java.util.Set;
import WayofTime.bloodmagic.client.IMeshProvider;

public class ItemBoundShovel extends ItemBoundTool implements IMeshProvider
{
    private static final Set<Block> EFFECTIVE_ON;
    
    public ItemBoundShovel() {
        super("shovel", 1.0f, ItemBoundShovel.EFFECTIVE_ON);
    }
    
    public boolean func_77644_a(final ItemStack stack, final EntityLivingBase target, final EntityLivingBase attacker) {
        return true;
    }
    
    public boolean func_179218_a(final ItemStack stack, final World world, final IBlockState block, final BlockPos pos, final EntityLivingBase entityLiving) {
        return true;
    }
    
    @Override
    protected void onBoundRelease(final ItemStack stack, final World world, final EntityPlayer player, final int charge) {
        if (world.field_72995_K) {
            return;
        }
        final int fortuneLvl = EnchantmentHelper.func_77506_a(Enchantments.field_185308_t, stack);
        final boolean silkTouch = EnchantmentHelper.func_77506_a(Enchantments.field_185306_r, stack) > 0;
        final int range = charge / 6;
        final HashMultiset<ItemStackWrapper> drops = (HashMultiset<ItemStackWrapper>)HashMultiset.create();
        final BlockPos playerPos = player.func_180425_c();
        for (int i = -range; i <= range; ++i) {
            for (int j = 0; j <= 2 * range; ++j) {
                for (int k = -range; k <= range; ++k) {
                    final BlockPos blockPos = playerPos.func_177982_a(i, j, k);
                    final IBlockState blockState = world.func_180495_p(blockPos);
                    if (!world.func_175623_d(blockPos)) {
                        final Material material = blockState.func_185904_a();
                        if (material == Material.field_151578_c || material == Material.field_151571_B || material == Material.field_151577_b || ItemBoundShovel.EFFECTIVE_ON.contains(blockState.func_177230_c())) {
                            final BlockEvent.BreakEvent event = new BlockEvent.BreakEvent(world, blockPos, blockState, player);
                            if (!MinecraftForge.EVENT_BUS.post((Event)event)) {
                                if (event.getResult() != Event.Result.DENY) {
                                    this.sharedHarvest(stack, world, player, blockPos, blockState, silkTouch, fortuneLvl);
                                }
                            }
                        }
                    }
                }
            }
        }
        NetworkHelper.getSoulNetwork(player).syphonAndDamage(player, SoulTicket.item(stack, world, (Entity)player, (int)(charge * charge * charge / 2.7)));
        world.func_72876_a((Entity)player, (double)playerPos.func_177958_n(), (double)playerPos.func_177956_o(), (double)playerPos.func_177952_p(), 0.5f, false);
    }
    
    @Override
    public Multimap<String, AttributeModifier> func_111205_h(final EntityEquipmentSlot equipmentSlot) {
        final Multimap<String, AttributeModifier> multimap = super.func_111205_h(equipmentSlot);
        if (equipmentSlot == EntityEquipmentSlot.MAINHAND) {
            multimap.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(ItemBoundShovel.field_111210_e, "Weapon modifier", 5.0, 0));
            multimap.put((Object)SharedMonsterAttributes.field_188790_f.func_111108_a(), (Object)new AttributeModifier(ItemBoundShovel.field_185050_h, "Tool modifier", -2.5, 0));
        }
        return multimap;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public ItemMeshDefinition getMeshDefinition() {
        return (ItemMeshDefinition)new CustomMeshDefinitionActivatable("bound_shovel");
    }
    
    @Override
    public void gatherVariants(final Consumer<String> variants) {
        variants.accept("active=true");
        variants.accept("active=false");
    }
    
    static {
        EFFECTIVE_ON = Sets.newHashSet((Object[])new Block[] { Blocks.field_150435_aG, Blocks.field_150346_d, Blocks.field_150458_ak, (Block)Blocks.field_150349_c, Blocks.field_150351_n, (Block)Blocks.field_150391_bh, (Block)Blocks.field_150354_m, Blocks.field_150433_aE, Blocks.field_150431_aC, Blocks.field_150425_aM });
    }
}
