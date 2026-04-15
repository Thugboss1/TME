// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import noppes.npcs.constants.EnumScriptType;
import noppes.npcs.controllers.IScriptHandler;
import noppes.npcs.controllers.ScriptContainer;
import net.minecraft.nbt.NBTTagInt;
import net.minecraft.nbt.NBTBase;
import noppes.npcs.controllers.data.Line;
import noppes.npcs.controllers.data.Lines;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.entity.EntityNPCInterface;

public class VersionCompatibility
{
    public static int ModRev;
    
    public static void CheckNpcCompatibility(final EntityNPCInterface npc, final NBTTagCompound compound) {
        if (npc.npcVersion == VersionCompatibility.ModRev) {
            return;
        }
        if (npc.npcVersion < 12) {
            CompatabilityFix(compound, npc.advanced.writeToNBT(new NBTTagCompound()));
            CompatabilityFix(compound, npc.ais.writeToNBT(new NBTTagCompound()));
            CompatabilityFix(compound, npc.stats.writeToNBT(new NBTTagCompound()));
            CompatabilityFix(compound, npc.display.writeToNBT(new NBTTagCompound()));
            CompatabilityFix(compound, npc.inventory.writeEntityToNBT(new NBTTagCompound()));
        }
        if (npc.npcVersion < 5) {
            String texture = compound.func_74779_i("Texture");
            texture = texture.replace("/mob/customnpcs/", "customnpcs:textures/entity/");
            texture = texture.replace("/mob/", "customnpcs:textures/entity/");
            compound.func_74778_a("Texture", texture);
        }
        if (npc.npcVersion < 6 && compound.func_74781_a("NpcInteractLines") instanceof NBTTagList) {
            final List<String> interactLines = NBTTags.getStringList(compound.func_150295_c("NpcInteractLines", 10));
            Lines lines = new Lines();
            for (int i = 0; i < interactLines.size(); ++i) {
                final Line line = new Line();
                line.setText((String)interactLines.toArray()[i]);
                lines.lines.put(i, line);
            }
            compound.func_74782_a("NpcInteractLines", (NBTBase)lines.writeToNBT());
            final List<String> worldLines = NBTTags.getStringList(compound.func_150295_c("NpcLines", 10));
            lines = new Lines();
            for (int j = 0; j < worldLines.size(); ++j) {
                final Line line2 = new Line();
                line2.setText((String)worldLines.toArray()[j]);
                lines.lines.put(j, line2);
            }
            compound.func_74782_a("NpcLines", (NBTBase)lines.writeToNBT());
            final List<String> attackLines = NBTTags.getStringList(compound.func_150295_c("NpcAttackLines", 10));
            lines = new Lines();
            for (int k = 0; k < attackLines.size(); ++k) {
                final Line line3 = new Line();
                line3.setText((String)attackLines.toArray()[k]);
                lines.lines.put(k, line3);
            }
            compound.func_74782_a("NpcAttackLines", (NBTBase)lines.writeToNBT());
            final List<String> killedLines = NBTTags.getStringList(compound.func_150295_c("NpcKilledLines", 10));
            lines = new Lines();
            for (int l = 0; l < killedLines.size(); ++l) {
                final Line line4 = new Line();
                line4.setText((String)killedLines.toArray()[l]);
                lines.lines.put(l, line4);
            }
            compound.func_74782_a("NpcKilledLines", (NBTBase)lines.writeToNBT());
        }
        if (npc.npcVersion == 12) {
            final NBTTagList list = compound.func_150295_c("StartPos", 3);
            if (list.func_74745_c() == 3) {
                final int z = ((NBTTagInt)list.func_74744_a(2)).func_150287_d();
                final int y = ((NBTTagInt)list.func_74744_a(1)).func_150287_d();
                final int x = ((NBTTagInt)list.func_74744_a(0)).func_150287_d();
                compound.func_74783_a("StartPosNew", new int[] { x, y, z });
            }
        }
        if (npc.npcVersion == 13) {
            boolean bo = compound.func_74767_n("HealthRegen");
            compound.func_74768_a("HealthRegen", (int)(bo ? 1 : 0));
            final NBTTagCompound comp = compound.func_74775_l("TransformStats");
            bo = comp.func_74767_n("HealthRegen");
            comp.func_74768_a("HealthRegen", (int)(bo ? 1 : 0));
            compound.func_74782_a("TransformStats", (NBTBase)comp);
        }
        if (npc.npcVersion == 15) {
            final NBTTagList list = compound.func_150295_c("ScriptsContainers", 10);
            if (list.func_74745_c() > 0) {
                final ScriptContainer script = new ScriptContainer(npc.script);
                for (int i = 0; i < list.func_74745_c(); ++i) {
                    final NBTTagCompound scriptOld = list.func_150305_b(i);
                    final EnumScriptType type = EnumScriptType.values()[scriptOld.func_74762_e("Type")];
                    final StringBuilder sb = new StringBuilder();
                    final ScriptContainer scriptContainer = script;
                    scriptContainer.script = sb.append(scriptContainer.script).append("\nfunction ").append(type.function).append("(event) {\n").append(scriptOld.func_74779_i("Script")).append("\n}").toString();
                    for (final String s : NBTTags.getStringList(compound.func_150295_c("ScriptList", 10))) {
                        if (!script.scripts.contains(s)) {
                            script.scripts.add(s);
                        }
                    }
                }
            }
            if (compound.func_74767_n("CanDespawn")) {
                compound.func_74768_a("SpawnCycle", 4);
            }
            if (compound.func_74762_e("RangeAndMelee") <= 0) {
                compound.func_74768_a("DistanceToMelee", 0);
            }
        }
        if (npc.npcVersion == 16) {
            compound.func_74778_a("HitSound", "random.bowhit");
            compound.func_74778_a("GroundSound", "random.break");
        }
        if (npc.npcVersion == 17) {
            if (compound.func_74779_i("NpcHurtSound").equals("minecraft:game.player.hurt")) {
                compound.func_74778_a("NpcHurtSound", "minecraft:entity.player.hurt");
            }
            if (compound.func_74779_i("NpcDeathSound").equals("minecraft:game.player.hurt")) {
                compound.func_74778_a("NpcDeathSound", "minecraft:entity.player.hurt");
            }
            if (compound.func_74779_i("FiringSound").equals("random.bow")) {
                compound.func_74778_a("FiringSound", "minecraft:entity.arrow.shoot");
            }
            if (compound.func_74779_i("HitSound").equals("random.bowhit")) {
                compound.func_74778_a("HitSound", "minecraft:entity.arrow.hit");
            }
            if (compound.func_74779_i("GroundSound").equals("random.break")) {
                compound.func_74778_a("GroundSound", "minecraft:block.stone.break");
            }
        }
        npc.npcVersion = VersionCompatibility.ModRev;
    }
    
    public static void CheckAvailabilityCompatibility(final ICompatibilty compatibilty, final NBTTagCompound compound) {
        if (compatibilty.getVersion() == VersionCompatibility.ModRev) {
            return;
        }
        CompatabilityFix(compound, compatibilty.writeToNBT(new NBTTagCompound()));
        compatibilty.setVersion(VersionCompatibility.ModRev);
    }
    
    private static void CompatabilityFix(final NBTTagCompound compound, final NBTTagCompound check) {
        final Collection<String> tags = check.func_150296_c();
        for (final String name : tags) {
            final NBTBase nbt = check.func_74781_a(name);
            if (!compound.func_74764_b(name)) {
                compound.func_74782_a(name, nbt);
            }
            else {
                if (!(nbt instanceof NBTTagCompound) || !(compound.func_74781_a(name) instanceof NBTTagCompound)) {
                    continue;
                }
                CompatabilityFix(compound.func_74775_l(name), (NBTTagCompound)nbt);
            }
        }
    }
    
    static {
        VersionCompatibility.ModRev = 18;
    }
}
