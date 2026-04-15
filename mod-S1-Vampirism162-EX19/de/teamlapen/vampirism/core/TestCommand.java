// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.core;

import net.minecraft.command.CommandBase;
import net.minecraftforge.server.command.CommandTreeBase;
import net.minecraftforge.server.command.CommandTreeHelp;
import net.minecraft.entity.passive.EntityCow;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumHand;
import de.teamlapen.vampirism.items.VampirismVampireSword;
import de.teamlapen.lib.VampLib;
import de.teamlapen.vampirism.world.gen.structure.VampirismTemplate;
import net.minecraft.world.gen.structure.template.PlacementSettings;
import net.minecraft.util.EnumFacing;
import de.teamlapen.vampirism.world.gen.structure.StructureManager;
import de.teamlapen.vampirism.world.GarlicChunkHandler;
import net.minecraft.util.math.ChunkPos;
import de.teamlapen.vampirism.tests.Tests;
import de.teamlapen.vampirism.world.gen.VampirismWorldGen;
import de.teamlapen.vampirism.util.VampireBookManager;
import net.minecraft.tileentity.TileEntity;
import de.teamlapen.vampirism.tileentity.TileTent;
import net.minecraft.util.math.RayTraceResult;
import de.teamlapen.lib.lib.util.UtilLib;
import de.teamlapen.vampirism.api.entity.player.actions.IActionHandler;
import de.teamlapen.vampirism.world.villages.VampirismVillage;
import de.teamlapen.vampirism.tileentity.TileTotem;
import de.teamlapen.vampirism.api.entity.vampire.IVampire;
import de.teamlapen.vampirism.api.entity.hunter.IHunter;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.Entity;
import de.teamlapen.vampirism.player.vampire.VampirePlayer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Collection;
import javax.annotation.Nullable;
import de.teamlapen.vampirism.api.entity.player.IFactionPlayer;
import de.teamlapen.vampirism.api.entity.player.skills.ISkillHandler;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.api.entity.player.skills.ISkill;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import de.teamlapen.vampirism.api.VampirismAPI;
import de.teamlapen.vampirism.player.skills.SkillManager;
import net.minecraft.command.WrongUsageException;
import de.teamlapen.vampirism.entity.factions.FactionPlayerHandler;
import java.util.Iterator;
import java.util.List;
import net.minecraft.profiler.Profiler;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.storage.MapData;
import net.minecraft.world.storage.MapDecoration;
import net.minecraft.item.ItemMap;
import de.teamlapen.vampirism.world.VampirismWorldData;
import net.minecraft.command.ICommand;
import net.minecraft.command.CommandException;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import de.teamlapen.vampirism.api.VReference;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import de.teamlapen.vampirism.VampirismMod;
import de.teamlapen.lib.lib.util.BasicCommand;

public class TestCommand extends BasicCommand
{
    public TestCommand() {
        if (VampirismMod.inDev) {
            this.aliases.add("vtest");
        }
        this.addSubcommand((ICommand)new SubCommand() {
            public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
                final EntityPlayer player = (EntityPlayer)func_71521_c(sender);
                final int entityMonster = player.func_130014_f_().countEntities(EnumCreatureType.MONSTER, false);
                final int entityMonsterSpawn = player.func_130014_f_().countEntities(EnumCreatureType.MONSTER, true);
                final int entityHunter = player.func_130014_f_().countEntities(VReference.HUNTER_CREATURE_TYPE, false);
                final int entityHunterSpawn = player.func_130014_f_().countEntities(VReference.HUNTER_CREATURE_TYPE, true);
                final int entityVampire = player.func_130014_f_().countEntities(VReference.VAMPIRE_CREATURE_TYPE, false);
                final int entityVampireSpawn = player.func_130014_f_().countEntities(VReference.VAMPIRE_CREATURE_TYPE, true);
                sender.func_145747_a((ITextComponent)new TextComponentString(String.format("Monster: %s (%s), Hunter: %s (%s), Vampire: %s (%s)", entityMonster, entityMonsterSpawn, entityHunter, entityHunterSpawn, entityVampire, entityVampireSpawn)));
            }
            
            public String func_71517_b() {
                return "info-entities";
            }
        });
        this.addSubcommand((ICommand)new SubCommand() {
            public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
                VampirismMod.log.t("************************************************************", new Object[0]);
                VampirismMod.log.t("", new Object[0]);
                VampirismMod.log.t("Marker %s", new Object[0]);
                if (args.length > 0) {
                    VampirismMod.log.t(func_71527_a((Object[])args), new Object[0]);
                }
                VampirismMod.log.t("", new Object[0]);
                VampirismMod.log.t("***********************************************************", new Object[0]);
            }
            
            public String func_71517_b() {
                return "marker";
            }
        });
        this.addSubcommand((ICommand)new SubCommand() {
            public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
                final World w = func_71521_c(sender).func_130014_f_();
                final VampirismWorldData worldData = VampirismWorldData.get(w);
                final BlockPos dungeonPos = worldData.getRandomVampireDungeon(func_71521_c(sender).func_70681_au());
                final ItemStack itemstack = ItemMap.func_190906_a(w, (double)dungeonPos.func_177958_n(), (double)dungeonPos.func_177952_p(), (byte)2, true, true);
                ItemMap.func_190905_a(w, itemstack);
                MapData.func_191094_a(itemstack, dungeonPos, "+", MapDecoration.Type.TARGET_X);
                func_71521_c(sender).func_71019_a(itemstack, false);
            }
            
            public String func_71517_b() {
                return "giveTestTargetMap";
            }
        });
        this.addSubcommand((ICommand)new SubCommand() {
            public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) {
                sender.func_145747_a((ITextComponent)new TextComponentString("Tick"));
                this.print(sender, "tick");
                sender.func_145747_a((ITextComponent)new TextComponentString("Garlic"));
                this.print(sender, "vampirism_checkGarlic");
            }
            
            public String func_71517_b() {
                return "garlic_profiler";
            }
            
            private void print(final ICommandSender var1, final String id) {
                final List<Profiler.Result> l = FMLCommonHandler.instance().getMinecraftServerInstance().field_71304_b.func_76321_b(id);
                for (final Profiler.Result r : l) {
                    var1.func_145747_a((ITextComponent)new TextComponentString("" + r.field_76331_c + ": " + r.field_76332_a + "|" + r.field_76330_b));
                }
            }
        });
        this.addSubcommand((ICommand)new SubCommand() {
            public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
                final IFactionPlayer factionPlayer = FactionPlayerHandler.get((EntityPlayer)func_71521_c(sender)).getCurrentFactionPlayer();
                if (factionPlayer == null) {
                    sender.func_145747_a((ITextComponent)new TextComponentString("You have to be in a faction"));
                    return;
                }
                if (args.length == 0) {
                    throw new WrongUsageException(this.func_71518_a(sender), new Object[0]);
                }
                if ("list".equals(args[0])) {
                    ((SkillManager)VampirismAPI.skillManager()).printSkills(factionPlayer.getFaction(), sender);
                    return;
                }
                if ("disableall".equals(args[0])) {
                    factionPlayer.getSkillHandler().resetSkills();
                    return;
                }
                final ISkill skill = (ISkill)VampirismRegistries.SKILLS.getValue(new ResourceLocation(args[0]));
                if (skill == null) {
                    sender.func_145747_a((ITextComponent)new TextComponentString("Skill with id " + args[0] + " could not be found for faction " + factionPlayer.getFaction().name()));
                    return;
                }
                if (factionPlayer.getSkillHandler().isSkillEnabled(skill)) {
                    factionPlayer.getSkillHandler().disableSkill(skill);
                    sender.func_145747_a((ITextComponent)new TextComponentString("Disabled skill"));
                    return;
                }
                final ISkillHandler.Result result = factionPlayer.getSkillHandler().canSkillBeEnabled(skill);
                if (result == ISkillHandler.Result.OK) {
                    factionPlayer.getSkillHandler().enableSkill(skill);
                    sender.func_145747_a((ITextComponent)new TextComponentString("Enabled skill"));
                }
                else {
                    sender.func_145747_a((ITextComponent)new TextComponentString("Could not enable skill " + result));
                }
            }
            
            public String func_71517_b() {
                return "skill";
            }
            
            public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos pos) {
                return (sender instanceof EntityPlayer) ? ((args.length == 1) ? func_175762_a(args, (Collection)this.getOptions((EntityPlayer)sender)) : this.getOptions((EntityPlayer)sender)) : Collections.emptyList();
            }
            
            @Override
            public String func_71518_a(final ICommandSender sender) {
                return this.func_71517_b() + " <skillname>";
            }
            
            private List<String> getOptions(final EntityPlayer sender) {
                final List<String> list = new ArrayList<String>();
                list.add("list");
                list.add("disableall");
                final IPlayableFaction faction = FactionPlayerHandler.get(sender).getCurrentFaction();
                VampirismAPI.skillManager().getSkillsForFaction(faction).forEach(skill -> list.add(skill.getRegistryName().toString()));
                return list;
            }
        });
        this.addSubcommand((ICommand)new SubCommand() {
            public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
                final VampirePlayer player = VampirePlayer.get((EntityPlayer)func_71521_c(sender));
                if (player.getLevel() > 0) {
                    player.useBlood(Integer.MAX_VALUE, true);
                }
            }
            
            public String func_71517_b() {
                return "emptyBloodBar";
            }
        });
        this.addSubcommand((ICommand)new SubCommand() {
            public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
                final EntityPlayer player = (EntityPlayer)func_71521_c(sender);
                final List l = player.func_130014_f_().func_72839_b((Entity)player, player.func_174813_aQ().func_72314_b(3.0, 2.0, 3.0));
                for (final Object o : l) {
                    if (o instanceof EntityCreature) {
                        final ResourceLocation id = EntityList.func_191301_a((Entity)o);
                        sender.func_145747_a((ITextComponent)new TextComponentString(id.toString()));
                    }
                    else {
                        sender.func_145747_a((ITextComponent)new TextComponentString("Not biteable " + o.getClass().getName()));
                    }
                }
            }
            
            public String func_71517_b() {
                return "entity";
            }
            
            @Override
            public int func_82362_a() {
                return 0;
            }
            
            @Override
            public String func_71518_a(final ICommandSender sender) {
                return this.func_71517_b();
            }
        });
        this.addSubcommand((ICommand)new SubCommand() {
            public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
                final EntityPlayer player = (EntityPlayer)func_71521_c(sender);
                final List<Entity> l = player.func_130014_f_().func_72839_b((Entity)player, player.func_174813_aQ().func_72314_b(3.0, 2.0, 3.0));
                for (final Entity o : l) {
                    final NBTTagCompound nbt = new NBTTagCompound();
                    o.func_189511_e(nbt);
                    VampirismMod.log.i("InfoEntity", "Data %s", nbt);
                }
                sender.func_145747_a((ITextComponent)new TextComponentString("Printed info to log"));
            }
            
            public String func_71517_b() {
                return "info-entity";
            }
        });
        this.addSubcommand((ICommand)new SubCommand() {
            public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
                final EntityPlayer player = (EntityPlayer)func_71521_c(sender);
                final ResourceLocation res = player.func_130014_f_().func_180494_b(player.func_180425_c()).getRegistryName();
                sender.func_145747_a((ITextComponent)new TextComponentString(res.toString()));
            }
            
            public String func_71517_b() {
                return "biome";
            }
            
            @Override
            public int func_82362_a() {
                return 0;
            }
        });
        this.addSubcommand((ICommand)new SubCommand() {
            public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
                final EntityPlayer player = (EntityPlayer)func_71521_c(sender);
                final List<EntityVillager> l = player.func_130014_f_().func_72872_a((Class)EntityVillager.class, player.func_174813_aQ().func_72314_b(3.0, 2.0, 3.0));
                for (final EntityVillager v : l) {
                    if (!(v instanceof IHunter)) {
                        if (v instanceof IVampire) {
                            continue;
                        }
                        TileTotem.makeAggressive(v, null);
                    }
                }
            }
            
            public String func_71517_b() {
                return "makeVillagerAgressive";
            }
        });
        this.addSubcommand((ICommand)new SubCommand() {
            public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
                final EntityPlayer player = (EntityPlayer)func_71521_c(sender);
                final IFactionPlayer factionPlayer = FactionPlayerHandler.get(player).getCurrentFactionPlayer();
                if (factionPlayer != null) {
                    final IActionHandler handler = factionPlayer.getActionHandler();
                    if (handler != null) {
                        handler.resetTimers();
                        sender.func_145747_a((ITextComponent)new TextComponentString("Reset Timers"));
                    }
                }
            }
            
            public String func_71517_b() {
                return "resetActions";
            }
        });
        this.addSubcommand((ICommand)new SubCommand() {
            public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
                final EntityPlayer player = (EntityPlayer)func_71521_c(sender);
                final RayTraceResult result = UtilLib.getPlayerLookingSpot(player, 5.0);
                if (result != null && result.field_72313_a == RayTraceResult.Type.BLOCK) {
                    final TileEntity tent = player.func_130014_f_().func_175625_s(result.func_178782_a());
                    if (tent != null && tent instanceof TileTent) {
                        ((TileTent)tent).setSpawn(true);
                        sender.func_145747_a((ITextComponent)new TextComponentString("Success"));
                    }
                }
            }
            
            public String func_71517_b() {
                return "tent";
            }
        });
        this.addSubcommand((ICommand)new SubCommand() {
            public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
                final EntityPlayer player = (EntityPlayer)func_71521_c(sender);
                player.field_71071_by.func_70441_a(VampireBookManager.getInstance().getRandomBook(player.func_70681_au()));
            }
            
            public String func_71517_b() {
                return "vampireBook";
            }
            
            @Override
            public int func_82362_a() {
                return 2;
            }
        });
        this.addSubcommand((ICommand)new SubCommand() {
            public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
                if (VampirismWorldGen.debug) {
                    VampirismWorldGen.debug = false;
                    func_152373_a(sender, (ICommand)this, "command.vampirism.test.gen_debug.false", new Object[0]);
                }
                else {
                    VampirismWorldGen.debug = true;
                    func_152373_a(sender, (ICommand)this, "command.vampirism.test.gen_debug.true", new Object[0]);
                }
            }
            
            public String func_71517_b() {
                return "debugGen";
            }
        });
        this.addSubcommand((ICommand)new SubCommand() {
            public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
                final EntityPlayer p = (EntityPlayer)func_71521_c(sender);
                Tests.runTests(p.func_130014_f_(), p);
            }
            
            public String func_71517_b() {
                return "runTests";
            }
        });
        this.addSubcommand((ICommand)new SubCommand() {
            public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
                if (sender instanceof EntityPlayer) {
                    sender.func_145747_a((ITextComponent)new TextComponentString("Garlic strength: " + VampirismAPI.getGarlicChunkHandler(sender.func_130014_f_()).getStrengthAtChunk(new ChunkPos(sender.func_180425_c()))));
                }
                if (args != null && args.length > 0 && "print".equals(args[0])) {
                    ((GarlicChunkHandler)VampirismAPI.getGarlicChunkHandler(sender.func_130014_f_())).printDebug(sender);
                }
            }
            
            public String func_71517_b() {
                return "garlicCheck";
            }
            
            @Override
            public int func_82362_a() {
                return 2;
            }
            
            @Override
            public String func_71518_a(final ICommandSender sender) {
                return this.func_71517_b() + "(print)";
            }
        });
        this.addSubcommand((ICommand)new SubCommand() {
            public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
                if (args.length == 0) {
                    throw new WrongUsageException("Missing structure name", new Object[0]);
                }
                final EntityPlayer p = (EntityPlayer)func_71521_c(sender);
                try {
                    final StructureManager.Structure s = StructureManager.Structure.valueOf(args[0]);
                    final VampirismTemplate template = StructureManager.get(s);
                    if (template == null) {
                        throw new CommandException("Structure " + s + " was not loaded", new Object[0]);
                    }
                    template.func_186253_b(p.field_70170_p, p.func_180425_c().func_177972_a(EnumFacing.NORTH), new PlacementSettings());
                }
                catch (final IllegalArgumentException e) {
                    throw new CommandException("Structure " + args[0] + " not found.", new Object[0]);
                }
            }
            
            public String func_71517_b() {
                return "place";
            }
            
            @Override
            public String func_71518_a(final ICommandSender sender) {
                return "place <structure>";
            }
        });
        this.addSubcommand((ICommand)new SubCommand() {
            public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
                final EntityPlayer p = (EntityPlayer)func_71521_c(sender);
                VampLib.proxy.getParticleHandler().spawnParticle(p.field_70170_p, ModParticles.HALLOWEEN, p.field_70165_t, p.field_70163_u, p.field_70161_v, new Object[0]);
            }
            
            public String func_71517_b() {
                return "halloween";
            }
        });
        this.addSubcommand((ICommand)new SubCommand() {
            public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
                final EntityPlayer player = (EntityPlayer)func_71521_c(sender);
                final ItemStack held = player.func_184614_ca();
                if (args.length != 1) {
                    throw new WrongUsageException("Only one argument (charge) accepted", new Object[0]);
                }
                float charge;
                try {
                    charge = Float.parseFloat(args[0]);
                }
                catch (final NumberFormatException e) {
                    throw new WrongUsageException("Argument has to be a float", new Object[0]);
                }
                if (held.func_77973_b() instanceof VampirismVampireSword) {
                    ((VampirismVampireSword)held.func_77973_b()).setCharged(held, charge);
                    player.func_184611_a(EnumHand.MAIN_HAND, held);
                }
                else {
                    sender.func_145747_a((ITextComponent)new TextComponentString("You have to hold a vampire sword in your main hand"));
                }
            }
            
            public String func_71517_b() {
                return "setSwordCharged";
            }
        });
        this.addSubcommand((ICommand)new SubCommand() {
            public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
                final EntityPlayer player = (EntityPlayer)func_71521_c(sender);
                final ItemStack held = player.func_184614_ca();
                if (args.length != 1) {
                    throw new WrongUsageException("Only one argument (trained) accepted", new Object[0]);
                }
                float charge;
                try {
                    charge = Float.parseFloat(args[0]);
                }
                catch (final NumberFormatException e) {
                    throw new WrongUsageException("Argument has to be a float", new Object[0]);
                }
                if (held.func_77973_b() instanceof VampirismVampireSword) {
                    ((VampirismVampireSword)held.func_77973_b()).setTrained(held, (EntityLivingBase)player, charge);
                    player.func_184611_a(EnumHand.MAIN_HAND, held);
                }
                else {
                    sender.func_145747_a((ITextComponent)new TextComponentString("You have to hold a vampire sword in your main hand"));
                }
            }
            
            public String func_71517_b() {
                return "setSwordTrained";
            }
        });
        this.addSubcommand((ICommand)new SubCommand() {
            public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
                final EntityPlayer player = (EntityPlayer)func_71521_c(sender);
                final EntityCow cow = new EntityCow(player.func_130014_f_());
                cow.func_70606_j(cow.func_110138_aP() / 4.2f);
                cow.func_82149_j((Entity)player);
                player.field_70170_p.func_72838_d((Entity)cow);
            }
            
            public String func_71517_b() {
                return "spawnTestAnimal";
            }
        });
        this.addSubcommand((ICommand)new SubCommand() {
            public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
                final EntityPlayer player = (EntityPlayer)func_71521_c(sender);
                player.func_70691_i(10000.0f);
            }
            
            public String func_71517_b() {
                return "heal";
            }
        });
        this.addSubcommand((ICommand)new CommandTreeHelp((CommandTreeBase)this));
    }
    
    public String func_71517_b() {
        return "vampirism-test";
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "/" + this.func_71517_b() + " <sub>";
    }
    
    public int func_82362_a() {
        return 2;
    }
    
    public abstract static class SubCommand extends CommandBase
    {
        private SubCommand() {
        }
        
        public boolean func_184882_a(final MinecraftServer server, final ICommandSender sender) {
            return VampirismMod.inDev || sender.func_70003_b(this.func_82362_a(), "vampirism-test." + this.func_71517_b());
        }
        
        public int func_82362_a() {
            return 3;
        }
        
        public String func_71518_a(final ICommandSender sender) {
            return this.func_71517_b();
        }
    }
}
