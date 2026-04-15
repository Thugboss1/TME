// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.server.command.sub;

import thecodex6824.thaumicaugmentation.common.integration.IntegrationAuraControl;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.command.CommandException;
import net.minecraft.entity.Entity;
import java.util.concurrent.CopyOnWriteArrayList;
import thecodex6824.thaumicaugmentation.common.world.biome.BiomeUtil;
import thecodex6824.thaumicaugmentation.common.integration.IntegrationHandler;
import thaumcraft.common.world.aura.AuraHandler;
import net.minecraftforge.common.DimensionManager;
import net.minecraft.command.CommandBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.command.WrongUsageException;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import java.util.function.BiFunction;

public class SubCommandFixAura implements ISubCommand
{
    private static final BiFunction<World, ChunkPos, Boolean> AURACONTROL_RESET_AURA;
    
    private static <A, B, C> C invoke(final BiFunction<A, B, C> func, final A a, final B b) {
        return func.apply(a, b);
    }
    
    @Override
    public void execute(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (args.length < 5) {
            int x = 0;
            int z = 0;
            int dim = 0;
            boolean force = false;
            if (args.length == 0) {
                final Entity e = sender.func_174793_f();
                if (e == null) {
                    sender.func_145747_a((ITextComponent)new TextComponentTranslation("thaumicaugmentation.command.not_entity", new Object[0]));
                    return;
                }
                final BlockPos pos = e.func_180425_c();
                x = pos.func_177958_n() >> 4;
                z = pos.func_177952_p() >> 4;
                dim = e.field_71093_bK;
            }
            else {
                if (args.length < 3) {
                    throw new WrongUsageException("thaumicaugmentation.command.fixaura.usage", new Object[0]);
                }
                final Entity e = sender.func_174793_f();
                final BlockPos pos = (e != null) ? e.func_180425_c() : BlockPos.field_177992_a;
                x = (int)CommandBase.func_175770_a((double)(pos.func_177958_n() >> 4), args[0], false).func_179628_a();
                z = (int)CommandBase.func_175770_a((double)(pos.func_177952_p() >> 4), args[1], false).func_179628_a();
                dim = CommandBase.func_175755_a(args[2]);
                if (args.length == 4) {
                    force = Boolean.parseBoolean(args[3]);
                }
            }
            final World world = (World)DimensionManager.getWorld(dim);
            if (world != null) {
                if (!world.func_190526_b(x, z)) {
                    sender.func_145747_a((ITextComponent)new TextComponentTranslation("thaumicaugmentation.command.chunk_not_generated", new Object[0]));
                    return;
                }
                if (AuraHandler.getAuraChunk(dim, x, z) == null || force) {
                    if (AuraHandler.getAuraChunk(dim, x, z) == null) {
                        sender.func_145747_a((ITextComponent)new TextComponentTranslation("thaumicaugmentation.command.fixaura.aura_regen", new Object[0]));
                    }
                    if ((!IntegrationHandler.isIntegrationPresent("auracontrol") || !SubCommandFixAura.AURACONTROL_RESET_AURA.apply(world, new ChunkPos(x * 16, z * 16))) && !BiomeUtil.generateNewAura(world, new BlockPos(x * 16, 0, z * 16), false)) {
                        sender.func_145747_a((ITextComponent)new TextComponentTranslation("thaumicaugmentation.command.fixaura.warn_rng_failed", new Object[0]));
                    }
                    CopyOnWriteArrayList<ChunkPos> list = AuraHandler.dirtyChunks.get(dim);
                    if (!AuraHandler.dirtyChunks.containsKey(dim)) {
                        list = new CopyOnWriteArrayList<ChunkPos>();
                        AuraHandler.dirtyChunks.put(dim, list);
                    }
                    final ChunkPos pos2 = new ChunkPos(x, z);
                    if (!list.contains(pos2)) {
                        list.add(pos2);
                    }
                    sender.func_145747_a((ITextComponent)new TextComponentTranslation("thaumicaugmentation.command.fixaura.aura_regen_done", new Object[0]));
                }
                else {
                    if (!world.func_82736_K().func_82766_b("doDaylightCycle")) {
                        sender.func_145747_a((ITextComponent)new TextComponentTranslation("thaumicaugmentation.command.fixaura.warn_daylight", new Object[0]));
                    }
                    sender.func_145747_a((ITextComponent)new TextComponentTranslation("thaumicaugmentation.command.fixaura.aura_ok", new Object[0]));
                }
            }
            else {
                sender.func_145747_a((ITextComponent)new TextComponentTranslation("thaumicaugmentation.command.dim_unloaded", new Object[0]));
            }
            return;
        }
        throw new WrongUsageException("thaumicaugmentation.command.fixaura.usage", new Object[0]);
    }
    
    @Override
    public String getName() {
        return "fixaura";
    }
    
    @Override
    public List<String> getTabCompletions(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos targetPos) {
        return Collections.emptyList();
    }
    
    @Override
    public boolean isUsernameIndex(final String[] args, final int index) {
        return false;
    }
    
    static {
        AURACONTROL_RESET_AURA = ((world, pos) -> invoke((w, p) -> ((IntegrationAuraControl)IntegrationHandler.getIntegration("auracontrol")).resetAura(w, p.field_77276_a, p.field_77275_b), world, pos));
    }
}
