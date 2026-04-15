// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.entity.data;

import noppes.npcs.entity.EntityProjectile;
import net.minecraft.item.Item;
import noppes.npcs.api.item.IItemStack;
import net.minecraft.pathfinding.Path;
import net.minecraft.util.math.BlockPos;
import noppes.npcs.util.ValueUtil;
import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.api.wrapper.ItemStackWrapper;
import net.minecraft.item.ItemStack;
import noppes.npcs.api.NpcAPI;
import net.minecraft.entity.Entity;
import noppes.npcs.controllers.data.Line;
import java.util.Arrays;
import net.minecraft.command.CommandBase;
import java.util.Collections;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import java.util.HashMap;
import noppes.npcs.NoppesUtilServer;
import net.minecraft.command.ICommandSender;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import java.util.ArrayList;
import net.minecraft.entity.EntityLivingBase;
import java.util.Map;
import java.util.List;
import noppes.npcs.entity.EntityNPCInterface;

public class DataScenes
{
    private EntityNPCInterface npc;
    public List<SceneContainer> scenes;
    public static Map<String, SceneState> StartedScenes;
    public static List<SceneContainer> ScenesToRun;
    private EntityLivingBase owner;
    private String ownerScene;
    
    public DataScenes(final EntityNPCInterface npc) {
        this.scenes = new ArrayList<SceneContainer>();
        this.owner = null;
        this.ownerScene = null;
        this.npc = npc;
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound compound) {
        final NBTTagList list = new NBTTagList();
        for (final SceneContainer scene : this.scenes) {
            list.func_74742_a((NBTBase)scene.writeToNBT(new NBTTagCompound()));
        }
        compound.func_74782_a("Scenes", (NBTBase)list);
        return compound;
    }
    
    public void readFromNBT(final NBTTagCompound compound) {
        final NBTTagList list = compound.func_150295_c("Scenes", 10);
        final List<SceneContainer> scenes = new ArrayList<SceneContainer>();
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final SceneContainer scene = new SceneContainer();
            scene.readFromNBT(list.func_150305_b(i));
            scenes.add(scene);
        }
        this.scenes = scenes;
    }
    
    public EntityLivingBase getOwner() {
        return this.owner;
    }
    
    public static void Toggle(final ICommandSender sender, final String id) {
        final SceneState state = DataScenes.StartedScenes.get(id.toLowerCase());
        if (state == null || state.paused) {
            Start(sender, id);
        }
        else {
            state.paused = true;
            NoppesUtilServer.NotifyOPs("Paused scene %s at %s", id, state.ticks);
        }
    }
    
    public static void Start(final ICommandSender sender, final String id) {
        final SceneState state = DataScenes.StartedScenes.get(id.toLowerCase());
        if (state == null) {
            NoppesUtilServer.NotifyOPs("Started scene %s", id);
            DataScenes.StartedScenes.put(id.toLowerCase(), new SceneState());
        }
        else if (state.paused) {
            state.paused = false;
            NoppesUtilServer.NotifyOPs("Started scene %s from %s", id, state.ticks);
        }
    }
    
    public static void Pause(final ICommandSender sender, final String id) {
        if (id == null) {
            for (final SceneState state : DataScenes.StartedScenes.values()) {
                state.paused = true;
            }
            NoppesUtilServer.NotifyOPs("Paused all scenes", new Object[0]);
        }
        else {
            final SceneState state2 = DataScenes.StartedScenes.get(id.toLowerCase());
            state2.paused = true;
            NoppesUtilServer.NotifyOPs("Paused scene %s at %s", id, state2.ticks);
        }
    }
    
    public static void Reset(final ICommandSender sender, final String id) {
        if (id == null) {
            if (DataScenes.StartedScenes.isEmpty()) {
                return;
            }
            DataScenes.StartedScenes = new HashMap<String, SceneState>();
            NoppesUtilServer.NotifyOPs("Reset all scene", new Object[0]);
        }
        else if (DataScenes.StartedScenes.remove(id.toLowerCase()) == null) {
            sender.func_145747_a((ITextComponent)new TextComponentTranslation("Unknown scene %s ", new Object[] { id }));
        }
        else {
            NoppesUtilServer.NotifyOPs("Reset scene %s", id);
        }
    }
    
    public void update() {
        for (final SceneContainer scene : this.scenes) {
            if (scene.validState()) {
                DataScenes.ScenesToRun.add(scene);
            }
        }
        if (this.owner != null && !DataScenes.StartedScenes.containsKey(this.ownerScene.toLowerCase())) {
            this.owner = null;
            this.ownerScene = null;
        }
    }
    
    public void addScene(final String name) {
        if (name.isEmpty()) {
            return;
        }
        final SceneContainer scene = new SceneContainer();
        scene.name = name;
        this.scenes.add(scene);
    }
    
    static {
        DataScenes.StartedScenes = new HashMap<String, SceneState>();
        DataScenes.ScenesToRun = new ArrayList<SceneContainer>();
    }
    
    public static class SceneState
    {
        public boolean paused;
        public int ticks;
        
        public SceneState() {
            this.paused = false;
            this.ticks = -1;
        }
    }
    
    public class SceneContainer
    {
        public int btn;
        public String name;
        public String lines;
        public boolean enabled;
        public int ticks;
        private SceneState state;
        private List<SceneEvent> events;
        
        public SceneContainer() {
            this.btn = 0;
            this.name = "";
            this.lines = "";
            this.enabled = false;
            this.ticks = -1;
            this.state = null;
            this.events = new ArrayList<SceneEvent>();
        }
        
        public NBTTagCompound writeToNBT(final NBTTagCompound compound) {
            compound.func_74757_a("Enabled", this.enabled);
            compound.func_74778_a("Name", this.name);
            compound.func_74778_a("Lines", this.lines);
            compound.func_74768_a("Button", this.btn);
            compound.func_74768_a("Ticks", this.ticks);
            return compound;
        }
        
        public boolean validState() {
            if (!this.enabled) {
                return false;
            }
            if (this.state != null) {
                if (DataScenes.StartedScenes.containsValue(this.state)) {
                    return !this.state.paused;
                }
                this.state = null;
            }
            this.state = DataScenes.StartedScenes.get(this.name.toLowerCase());
            if (this.state == null) {
                this.state = DataScenes.StartedScenes.get(this.btn + "btn");
            }
            return this.state != null && !this.state.paused;
        }
        
        public void readFromNBT(final NBTTagCompound compound) {
            this.enabled = compound.func_74767_n("Enabled");
            this.name = compound.func_74779_i("Name");
            this.lines = compound.func_74779_i("Lines");
            this.btn = compound.func_74762_e("Button");
            this.ticks = compound.func_74762_e("Ticks");
            final ArrayList<SceneEvent> events = new ArrayList<SceneEvent>();
            for (final String line : this.lines.split("\r\n|\r|\n")) {
                final SceneEvent event = SceneEvent.parse(line);
                if (event != null) {
                    events.add(event);
                }
            }
            Collections.sort(events);
            this.events = events;
        }
        
        public void update() {
            if (!this.enabled || this.events.isEmpty() || this.state == null) {
                return;
            }
            for (final SceneEvent event : this.events) {
                if (event.ticks > this.state.ticks) {
                    break;
                }
                if (event.ticks != this.state.ticks) {
                    continue;
                }
                try {
                    this.handle(event);
                }
                catch (final Exception ex) {}
            }
            this.ticks = this.state.ticks;
        }
        
        private void handle(final SceneEvent event) throws Exception {
            if (event.type == SceneType.MOVE) {
                String[] param = event.param.split(" ");
                while (param.length > 1) {
                    boolean move = false;
                    if (param[0].startsWith("to")) {
                        move = true;
                    }
                    else if (!param[0].startsWith("tp")) {
                        break;
                    }
                    BlockPos pos = null;
                    if (param[0].startsWith("@")) {
                        final EntityLivingBase entitylivingbase = (EntityLivingBase)CommandBase.func_184884_a(DataScenes.this.npc.func_184102_h(), (ICommandSender)DataScenes.this.npc, param[0], (Class)EntityLivingBase.class);
                        if (entitylivingbase != null) {
                            pos = entitylivingbase.func_180425_c();
                        }
                        param = Arrays.copyOfRange(param, 2, param.length);
                    }
                    else {
                        if (param.length < 4) {
                            return;
                        }
                        pos = CommandBase.func_175757_a((ICommandSender)DataScenes.this.npc, param, 1, false);
                        param = Arrays.copyOfRange(param, 4, param.length);
                    }
                    if (pos == null) {
                        continue;
                    }
                    DataScenes.this.npc.ais.setStartPos(pos);
                    DataScenes.this.npc.func_70661_as().func_75499_g();
                    if (move) {
                        final Path pathentity = DataScenes.this.npc.func_70661_as().func_179680_a(pos);
                        DataScenes.this.npc.func_70661_as().func_75484_a(pathentity, 1.0);
                    }
                    else {
                        if (DataScenes.this.npc.isInRange(pos.func_177958_n() + 0.5, pos.func_177956_o(), pos.func_177952_p() + 0.5, 2.0)) {
                            continue;
                        }
                        DataScenes.this.npc.func_70107_b(pos.func_177958_n() + 0.5, (double)pos.func_177956_o(), pos.func_177952_p() + 0.5);
                    }
                }
            }
            else if (event.type == SceneType.SAY) {
                DataScenes.this.npc.saySurrounding(new Line(event.param));
            }
            else if (event.type == SceneType.ROTATE) {
                DataScenes.this.npc.lookAi.func_75251_c();
                if (event.param.startsWith("@")) {
                    final EntityLivingBase entitylivingbase2 = (EntityLivingBase)CommandBase.func_184884_a(DataScenes.this.npc.func_184102_h(), (ICommandSender)DataScenes.this.npc, event.param, (Class)EntityLivingBase.class);
                    DataScenes.this.npc.lookAi.rotate((Entity)DataScenes.this.npc.field_70170_p.func_72890_a((Entity)entitylivingbase2, 30.0));
                }
                else {
                    DataScenes.this.npc.lookAi.rotate(Integer.parseInt(event.param));
                }
            }
            else if (event.type == SceneType.EQUIP) {
                final String[] args = event.param.split(" ");
                if (args.length < 2) {
                    return;
                }
                IItemStack itemstack = null;
                if (!args[1].equalsIgnoreCase("none")) {
                    final Item item = CommandBase.func_147179_f((ICommandSender)DataScenes.this.npc, args[1]);
                    final int i = (args.length >= 3) ? CommandBase.func_175764_a(args[2], 1, 64) : 1;
                    final int j = (args.length >= 4) ? CommandBase.func_175755_a(args[3]) : 0;
                    itemstack = NpcAPI.Instance().getIItemStack(new ItemStack(item, i, j));
                }
                if (args[0].equalsIgnoreCase("main")) {
                    DataScenes.this.npc.inventory.weapons.put(0, itemstack);
                }
                else if (args[0].equalsIgnoreCase("off")) {
                    DataScenes.this.npc.inventory.weapons.put(2, itemstack);
                }
                else if (args[0].equalsIgnoreCase("proj")) {
                    DataScenes.this.npc.inventory.weapons.put(1, itemstack);
                }
                else if (args[0].equalsIgnoreCase("head")) {
                    DataScenes.this.npc.inventory.armor.put(0, itemstack);
                }
                else if (args[0].equalsIgnoreCase("body")) {
                    DataScenes.this.npc.inventory.armor.put(1, itemstack);
                }
                else if (args[0].equalsIgnoreCase("legs")) {
                    DataScenes.this.npc.inventory.armor.put(2, itemstack);
                }
                else if (args[0].equalsIgnoreCase("boots")) {
                    DataScenes.this.npc.inventory.armor.put(3, itemstack);
                }
            }
            else if (event.type == SceneType.ATTACK) {
                if (event.param.equals("none")) {
                    DataScenes.this.npc.func_70624_b(null);
                }
                else {
                    final EntityLivingBase entity = (EntityLivingBase)CommandBase.func_184884_a(DataScenes.this.npc.func_184102_h(), (ICommandSender)DataScenes.this.npc, event.param, (Class)EntityLivingBase.class);
                    if (entity != null) {
                        DataScenes.this.npc.func_70624_b(entity);
                    }
                }
            }
            else if (event.type == SceneType.THROW) {
                final String[] args = event.param.split(" ");
                final EntityLivingBase entity2 = (EntityLivingBase)CommandBase.func_184884_a(DataScenes.this.npc.func_184102_h(), (ICommandSender)DataScenes.this.npc, args[0], (Class)EntityLivingBase.class);
                if (entity2 == null) {
                    return;
                }
                float damage = Float.parseFloat(args[1]);
                if (damage <= 0.0f) {
                    damage = 0.01f;
                }
                ItemStack stack = ItemStackWrapper.MCItem(DataScenes.this.npc.inventory.getProjectile());
                if (args.length > 2) {
                    final Item item2 = CommandBase.func_147179_f((ICommandSender)DataScenes.this.npc, args[2]);
                    stack = new ItemStack(item2, 1, 0);
                }
                final EntityProjectile projectile = DataScenes.this.npc.shoot(entity2, 100, stack, false);
                projectile.damage = damage;
            }
            else if (event.type == SceneType.ANIMATE) {
                DataScenes.this.npc.animateAi.temp = 0;
                if (event.param.equalsIgnoreCase("sleep")) {
                    DataScenes.this.npc.animateAi.temp = 2;
                }
                else if (event.param.equalsIgnoreCase("sneak")) {
                    DataScenes.this.npc.ais.animationType = 4;
                }
                else if (event.param.equalsIgnoreCase("normal")) {
                    DataScenes.this.npc.ais.animationType = 0;
                }
                else if (event.param.equalsIgnoreCase("sit")) {
                    DataScenes.this.npc.animateAi.temp = 1;
                }
                else if (event.param.equalsIgnoreCase("crawl")) {
                    DataScenes.this.npc.ais.animationType = 7;
                }
                else if (event.param.equalsIgnoreCase("bow")) {
                    DataScenes.this.npc.animateAi.temp = 11;
                }
                else if (event.param.equalsIgnoreCase("yes")) {
                    DataScenes.this.npc.animateAi.temp = 13;
                }
                else if (event.param.equalsIgnoreCase("no")) {
                    DataScenes.this.npc.animateAi.temp = 12;
                }
            }
            else if (event.type == SceneType.COMMAND) {
                NoppesUtilServer.runCommand((ICommandSender)DataScenes.this.npc, DataScenes.this.npc.func_70005_c_(), event.param, null);
            }
            else if (event.type == SceneType.STATS) {
                final int k = event.param.indexOf(" ");
                if (k <= 0) {
                    return;
                }
                final String type = event.param.substring(0, k).toLowerCase();
                final String value = event.param.substring(k).trim();
                try {
                    if (type.equals("walking_speed")) {
                        DataScenes.this.npc.ais.setWalkingSpeed(ValueUtil.CorrectInt(Integer.parseInt(value), 0, 10));
                    }
                    else if (type.equals("size")) {
                        DataScenes.this.npc.display.setSize(ValueUtil.CorrectInt(Integer.parseInt(value), 1, 30));
                    }
                    else {
                        NoppesUtilServer.NotifyOPs("Unknown scene stat: " + type, new Object[0]);
                    }
                }
                catch (final NumberFormatException e) {
                    NoppesUtilServer.NotifyOPs("Unknown scene stat " + type + " value: " + value, new Object[0]);
                }
            }
            else if (event.type == SceneType.FACTION) {
                DataScenes.this.npc.setFaction(Integer.parseInt(event.param));
            }
            else if (event.type == SceneType.FOLLOW) {
                if (event.param.equalsIgnoreCase("none")) {
                    DataScenes.this.owner = null;
                    DataScenes.this.ownerScene = null;
                }
                else {
                    final EntityLivingBase entity = (EntityLivingBase)CommandBase.func_184884_a(DataScenes.this.npc.func_184102_h(), (ICommandSender)DataScenes.this.npc, event.param, (Class)EntityLivingBase.class);
                    if (entity == null) {
                        return;
                    }
                    DataScenes.this.owner = entity;
                    DataScenes.this.ownerScene = this.name;
                }
            }
        }
    }
    
    public static class SceneEvent implements Comparable<SceneEvent>
    {
        public int ticks;
        public SceneType type;
        public String param;
        
        public SceneEvent() {
            this.ticks = 0;
            this.param = "";
        }
        
        @Override
        public String toString() {
            return this.ticks + " " + this.type.name() + " " + this.param;
        }
        
        public static SceneEvent parse(String str) {
            final SceneEvent event = new SceneEvent();
            int i = str.indexOf(" ");
            if (i <= 0) {
                return null;
            }
            try {
                event.ticks = Integer.parseInt(str.substring(0, i));
                str = str.substring(i + 1);
            }
            catch (final NumberFormatException ex) {
                return null;
            }
            i = str.indexOf(" ");
            if (i <= 0) {
                return null;
            }
            final String name = str.substring(0, i);
            for (final SceneType type : SceneType.values()) {
                if (name.equalsIgnoreCase(type.name())) {
                    event.type = type;
                }
            }
            if (event.type == null) {
                return null;
            }
            event.param = str.substring(i + 1);
            return event;
        }
        
        @Override
        public int compareTo(final SceneEvent o) {
            return this.ticks - o.ticks;
        }
    }
    
    public enum SceneType
    {
        ANIMATE, 
        MOVE, 
        FACTION, 
        COMMAND, 
        EQUIP, 
        THROW, 
        ATTACK, 
        FOLLOW, 
        SAY, 
        ROTATE, 
        STATS;
    }
}
