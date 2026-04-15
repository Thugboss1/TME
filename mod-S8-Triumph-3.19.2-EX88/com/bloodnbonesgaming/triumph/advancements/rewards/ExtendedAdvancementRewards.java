// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements.rewards;

import net.minecraft.entity.item.EntityItem;
import java.util.Iterator;
import net.minecraft.command.CommandResultStats;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.ResourceLocation;
import net.minecraft.command.FunctionObject;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.advancements.AdvancementRewards;

public class ExtendedAdvancementRewards extends AdvancementRewards
{
    private final List<ItemStack> itemRewards;
    private final List<SkillableReward> skillable;
    protected final List<FunctionObject.CacheableFunction> functions;
    
    public ExtendedAdvancementRewards(final int experience, final ResourceLocation[] loot, final ResourceLocation[] recipes, final List<FunctionObject.CacheableFunction> functions, final List<ItemStack> itemRewards, final List<SkillableReward> skillable) {
        super(experience, loot, recipes, FunctionObject.CacheableFunction.field_193519_a);
        this.itemRewards = itemRewards;
        this.skillable = skillable;
        this.functions = functions;
    }
    
    public void func_192113_a(final EntityPlayerMP player) {
        super.func_192113_a(player);
        boolean updateInv = false;
        for (final ItemStack reward : this.itemRewards) {
            if (reward != null && reward != ItemStack.field_190927_a) {
                if (player.func_191521_c(reward.func_77946_l())) {
                    player.field_70170_p.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187638_cR, SoundCategory.PLAYERS, 0.2f, ((player.func_70681_au().nextFloat() - player.func_70681_au().nextFloat()) * 0.7f + 1.0f) * 2.0f);
                    updateInv = true;
                }
                else {
                    final EntityItem entityitem = player.func_71019_a(reward.func_77946_l(), false);
                    if (entityitem == null) {
                        continue;
                    }
                    entityitem.func_174868_q();
                    entityitem.func_145797_a(player.func_70005_c_());
                }
            }
        }
        if (updateInv) {
            player.field_71069_bz.func_75142_b();
            player.field_70170_p.func_73046_m().func_184103_al().func_72385_f(player);
        }
        if (!this.skillable.isEmpty()) {
            for (final SkillableReward reward2 : this.skillable) {
                reward2.apply(player);
            }
        }
        for (final FunctionObject.CacheableFunction function : this.functions) {
            final MinecraftServer minecraftserver = player.field_71133_b;
            final FunctionObject functionobject = function.func_193518_a(minecraftserver.func_193030_aL());
            if (functionobject != null) {
                final ICommandSender icommandsender = (ICommandSender)new ICommandSender() {
                    public String func_70005_c_() {
                        return player.func_70005_c_();
                    }
                    
                    public ITextComponent func_145748_c_() {
                        return player.func_145748_c_();
                    }
                    
                    public void func_145747_a(final ITextComponent component) {
                    }
                    
                    public boolean func_70003_b(final int permLevel, final String commandName) {
                        return permLevel <= 2;
                    }
                    
                    public BlockPos func_180425_c() {
                        return player.func_180425_c();
                    }
                    
                    public Vec3d func_174791_d() {
                        return player.func_174791_d();
                    }
                    
                    public World func_130014_f_() {
                        return player.field_70170_p;
                    }
                    
                    public Entity func_174793_f() {
                        return (Entity)player;
                    }
                    
                    public boolean func_174792_t_() {
                        return minecraftserver.field_71305_c[0].func_82736_K().func_82766_b("commandBlockOutput");
                    }
                    
                    public void func_174794_a(final CommandResultStats.Type type, final int amount) {
                        player.func_174794_a(type, amount);
                    }
                    
                    public MinecraftServer func_184102_h() {
                        return player.func_184102_h();
                    }
                };
                minecraftserver.func_193030_aL().func_194019_a(functionobject, icommandsender);
            }
        }
    }
}
