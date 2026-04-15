// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.util;

import net.minecraftforge.fml.relauncher.ReflectionHelper;
import de.teamlapen.vampirism.api.entity.factions.IFactionPlayerHandler;
import de.teamlapen.vampirism.api.items.IFactionLevelItem;
import net.minecraft.item.ItemStack;
import de.teamlapen.vampirism.VampirismMod;
import de.teamlapen.vampirism.core.ModBiomes;
import de.teamlapen.vampirism.api.entity.player.skills.ISkill;
import de.teamlapen.vampirism.api.entity.player.skills.ISkillHandler;
import net.minecraftforge.server.permission.PermissionAPI;
import de.teamlapen.vampirism.config.Configs;
import de.teamlapen.vampirism.api.entity.player.vampire.IVampirePlayer;
import javax.annotation.Nullable;
import de.teamlapen.vampirism.api.entity.vampire.IVampire;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import de.teamlapen.vampirism.api.VReference;
import de.teamlapen.vampirism.entity.factions.FactionPlayerHandler;
import net.minecraft.util.math.ChunkPos;
import javax.annotation.Nonnull;
import de.teamlapen.vampirism.api.EnumStrength;
import net.minecraft.entity.Entity;
import net.minecraft.block.state.IBlockState;
import de.teamlapen.vampirism.config.Balance;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import de.teamlapen.vampirism.tileentity.TileTotem;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import de.teamlapen.vampirism.api.VampirismAPI;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import java.lang.reflect.Method;

public class Helper
{
    private static Method reflectionMethodExperiencePoints;
    
    public static boolean gettingSundamge(final EntityLivingBase entity) {
        entity.func_130014_f_().field_72984_F.func_76320_a("vampirism_checkSundamage");
        if (entity instanceof EntityPlayer && ((EntityPlayer)entity).func_175149_v()) {
            return false;
        }
        if (VampirismAPI.sundamageRegistry().getSundamageInDim(entity.func_130014_f_().field_73011_w.getDimension()) && !entity.func_130014_f_().func_72896_J()) {
            final float angle = entity.func_130014_f_().func_72826_c(1.0f);
            if (angle > 0.78 || angle < 0.24) {
                final BlockPos pos = new BlockPos(entity.field_70165_t, entity.field_70163_u + MathHelper.func_76131_a(entity.field_70131_O / 2.0f, 0.0f, 2.0f), entity.field_70161_v);
                if (canBlockSeeSun(entity.func_130014_f_(), pos)) {
                    try {
                        final Biome biome = entity.func_130014_f_().func_180494_b(pos);
                        if (VampirismAPI.sundamageRegistry().getSundamageInBiome(biome) && !TileTotem.isInsideVampireAreaCached(entity.func_130014_f_().field_73011_w.getDimension(), new BlockPos(entity.field_70165_t, entity.field_70163_u + 1.0, entity.field_70161_v))) {
                            entity.func_130014_f_().field_72984_F.func_76319_b();
                            return true;
                        }
                    }
                    catch (final NullPointerException ex) {}
                }
            }
        }
        entity.func_130014_f_().field_72984_F.func_76319_b();
        return false;
    }
    
    public static boolean canBlockSeeSun(final World world, final BlockPos pos) {
        if (pos.func_177956_o() >= world.func_181545_F()) {
            return world.func_175678_i(pos);
        }
        BlockPos blockpos = new BlockPos(pos.func_177958_n(), world.func_181545_F(), pos.func_177952_p());
        if (!world.func_175678_i(blockpos)) {
            return false;
        }
        int liquidBlocks = 0;
        for (blockpos = blockpos.func_177977_b(); blockpos.func_177956_o() > pos.func_177956_o(); blockpos = blockpos.func_177977_b()) {
            final IBlockState iblockstate = world.func_180495_p(blockpos);
            if (iblockstate.func_177230_c().getLightOpacity(iblockstate, (IBlockAccess)world, blockpos) > 0) {
                if (!iblockstate.func_185904_a().func_76224_d()) {
                    return false;
                }
                if (++liquidBlocks >= Balance.vp.SUNDAMAGE_WATER_BLOCKS) {
                    return false;
                }
            }
        }
        return true;
    }
    
    @Nonnull
    public static EnumStrength getGarlicStrength(final Entity e) {
        return getGarlicStrengthAt(e.func_130014_f_(), e.func_180425_c());
    }
    
    @Nonnull
    public static EnumStrength getGarlicStrengthAt(final World world, final BlockPos pos) {
        return VampirismAPI.getGarlicChunkHandler(world).getStrengthAtChunk(new ChunkPos(pos));
    }
    
    public static boolean canBecomeVampire(final EntityPlayer player) {
        return FactionPlayerHandler.get(player).canJoin(VReference.VAMPIRE_FACTION);
    }
    
    public static boolean canTurnPlayer(final IVampire biter, @Nullable final EntityPlayer target) {
        if (biter instanceof IVampirePlayer) {
            return Configs.playerCanTurnPlayer && PermissionAPI.hasPermission(((IVampirePlayer)biter).getRepresentingPlayer(), "vampirism.infect.player");
        }
        return !Configs.disable_mob_bite_infection;
    }
    
    public static boolean isVampire(final Entity entity) {
        return VReference.VAMPIRE_FACTION.equals(VampirismAPI.factionRegistry().getFaction(entity));
    }
    
    public static boolean isHunter(final Entity entity) {
        return VReference.HUNTER_FACTION.equals(VampirismAPI.factionRegistry().getFaction(entity));
    }
    
    public static boolean areSkillsEnabled(final ISkillHandler skillHandler, final ISkill... skills) {
        for (final ISkill skill : skills) {
            if (!skillHandler.isSkillEnabled(skill)) {
                return false;
            }
        }
        return true;
    }
    
    public static boolean isEntityInVampireBiome(final Entity e) {
        if (e == null) {
            return false;
        }
        try {
            return ModBiomes.vampireForest.getRegistryName().equals((Object)e.func_130014_f_().func_180494_b(e.func_180425_c()).getRegistryName());
        }
        catch (final NullPointerException e2) {
            VampirismMod.log.e("Helper", e2, "Nullpointer when checking biome. This is strange and should not happen", new Object[0]);
            return false;
        }
    }
    
    public static boolean canUseFactionItem(final ItemStack stack, final IFactionLevelItem item, final IFactionPlayerHandler playerHandler) {
        final IPlayableFaction usingFaction = item.getUsingFaction(stack);
        final ISkill requiredSkill = item.getRequiredSkill(stack);
        final int reqLevel = item.getMinLevel(stack);
        return (usingFaction == null || playerHandler.isInFaction(usingFaction)) && playerHandler.getCurrentLevel() >= reqLevel && (requiredSkill == null || (playerHandler.getCurrentFactionPlayer() != null && playerHandler.getCurrentFactionPlayer().getSkillHandler().isSkillEnabled(requiredSkill)));
    }
    
    public static int getExperiencePoints(final EntityLivingBase entity, final EntityPlayer player) {
        try {
            if (Helper.reflectionMethodExperiencePoints == null) {
                Helper.reflectionMethodExperiencePoints = ReflectionHelper.findMethod((Class)EntityLivingBase.class, "getExperiencePoints", "func_70693_a", new Class[] { EntityPlayer.class });
            }
            return (int)Helper.reflectionMethodExperiencePoints.invoke(entity, player);
        }
        catch (final Exception e) {
            VampirismMod.log.e("Helper", e, "Failed to get experience points", new Object[0]);
            return 0;
        }
    }
}
