// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.rod;

import java.util.WeakHashMap;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.RayTraceResult;
import vazkii.botania.api.item.IManaProficiencyArmor;
import vazkii.botania.common.Botania;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraft.entity.Entity;
import vazkii.botania.common.item.equipment.tool.ToolCommons;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.item.EnumAction;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Map;
import vazkii.botania.api.mana.IManaUsingItem;
import vazkii.botania.common.item.ItemMod;

public class ItemSmeltRod extends ItemMod implements IManaUsingItem
{
    private static final int TIME = 10;
    private static final int COST = 300;
    private static final int COST_PER_TICK = 30;
    public static final Map<EntityPlayer, SmeltData> playerData;
    
    public ItemSmeltRod() {
        super("smeltRod");
        this.func_77625_d(1);
    }
    
    @Nonnull
    public EnumAction func_77661_b(final ItemStack par1ItemStack) {
        return EnumAction.BOW;
    }
    
    public int func_77626_a(final ItemStack par1ItemStack) {
        return 72000;
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        player.func_184598_c(hand);
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)player.func_184586_b(hand));
    }
    
    public void onUsingTick(final ItemStack stack, final EntityLivingBase living, final int time) {
        if (!(living instanceof EntityPlayer)) {
            return;
        }
        final EntityPlayer p = (EntityPlayer)living;
        if (!ManaItemHandler.requestManaExactForTool(stack, p, 30, false)) {
            return;
        }
        final RayTraceResult pos = ToolCommons.raytraceFromEntity(p.field_70170_p, (Entity)p, false, 32.0);
        if (pos != null && pos.func_178782_a() != null) {
            final IBlockState state = p.field_70170_p.func_180495_p(pos.func_178782_a());
            final ItemStack blockStack = new ItemStack(state.func_177230_c(), 1, state.func_177230_c().func_176201_c(state));
            final ItemStack result = FurnaceRecipes.func_77602_a().func_151395_a(blockStack);
            if (!result.func_190926_b() && result.func_77973_b() instanceof ItemBlock) {
                boolean decremented = false;
                if (ItemSmeltRod.playerData.containsKey(p)) {
                    final SmeltData data = ItemSmeltRod.playerData.get(p);
                    if (data.equalPos(pos)) {
                        final SmeltData smeltData = data;
                        --smeltData.progress;
                        decremented = true;
                        if (data.progress <= 0) {
                            if (!p.field_70170_p.field_72995_K) {
                                p.field_70170_p.func_180501_a(pos.func_178782_a(), Block.func_149634_a(result.func_77973_b()).func_176203_a(result.func_77952_i()), 3);
                                p.field_70170_p.func_184148_a((EntityPlayer)null, p.field_70165_t, p.field_70163_u, p.field_70161_v, SoundEvents.field_187649_bu, SoundCategory.PLAYERS, 0.6f, 1.0f);
                                p.field_70170_p.func_184148_a((EntityPlayer)null, p.field_70165_t, p.field_70163_u, p.field_70161_v, SoundEvents.field_187643_bs, SoundCategory.PLAYERS, 1.0f, 1.0f);
                                ManaItemHandler.requestManaExactForTool(stack, p, 30, true);
                                ItemSmeltRod.playerData.remove(p);
                                decremented = false;
                            }
                            for (int i = 0; i < 25; ++i) {
                                final double x = pos.func_178782_a().func_177958_n() + Math.random();
                                final double y = pos.func_178782_a().func_177956_o() + Math.random();
                                final double z = pos.func_178782_a().func_177952_p() + Math.random();
                                Botania.proxy.wispFX(x, y, z, 1.0f, 0.2f, 0.2f, 0.5f, (float)(-Math.random()) / 10.0f);
                            }
                        }
                    }
                }
                if (!decremented) {
                    ItemSmeltRod.playerData.put(p, new SmeltData(pos, IManaProficiencyArmor.Helper.hasProficiency(p, stack) ? 6 : 10));
                }
                else {
                    for (int j = 0; j < 2; ++j) {
                        final double x2 = pos.func_178782_a().func_177958_n() + Math.random();
                        final double y2 = pos.func_178782_a().func_177956_o() + Math.random();
                        final double z2 = pos.func_178782_a().func_177952_p() + Math.random();
                        Botania.proxy.wispFX(x2, y2, z2, 1.0f, 0.2f, 0.2f, 0.5f, (float)(-Math.random()) / 10.0f);
                    }
                    if (time % 10 == 0) {
                        p.field_70170_p.func_184148_a((EntityPlayer)null, p.field_70165_t, p.field_70163_u, p.field_70161_v, SoundEvents.field_187643_bs, SoundCategory.PLAYERS, (float)Math.random() / 2.0f + 0.5f, 1.0f);
                    }
                }
            }
        }
    }
    
    @Override
    public boolean usesMana(final ItemStack stack) {
        return true;
    }
    
    static {
        playerData = new WeakHashMap<EntityPlayer, SmeltData>();
    }
    
    static class SmeltData
    {
        public final RayTraceResult pos;
        public int progress;
        
        public SmeltData(final RayTraceResult pos, final int progress) {
            this.pos = pos;
            this.progress = progress;
        }
        
        public boolean equalPos(final RayTraceResult pos) {
            return pos.func_178782_a().equals((Object)this.pos.func_178782_a());
        }
    }
}
