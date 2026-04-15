// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.reflect;

import javax.annotation.Nonnull;
import com.google.common.io.Resources;
import com.google.common.base.Charsets;
import java.io.File;
import com.google.common.io.LineProcessor;
import java.util.Iterator;
import java.lang.reflect.Field;
import java.util.Map;
import net.minecraftforge.fml.common.asm.transformers.deobf.FMLDeobfuscatingRemapper;
import java.util.HashMap;
import java.io.IOException;
import net.minecraft.launchwrapper.Launch;
import com.google.common.base.Objects;
import org.objectweb.asm.commons.Remapper;

public class ObfMapping
{
    public static ObfRemapper obfMapper;
    public static Remapper mcpMapper;
    public static final boolean obfuscated;
    public String s_owner;
    public String s_name;
    public String s_desc;
    
    public static void loadMCPRemapper() {
        if (ObfMapping.mcpMapper == null) {
            ObfMapping.mcpMapper = new MCPRemapper();
        }
    }
    
    public static void init() {
        if (!ObfMapping.obfuscated) {
            loadMCPRemapper();
        }
    }
    
    public ObfMapping(final String owner) {
        this(owner, "", "");
    }
    
    public ObfMapping(final String owner, final String name) {
        this(owner, name, "");
    }
    
    public ObfMapping(final String owner, final String name, final String desc) {
        this.s_owner = owner;
        this.s_name = name;
        this.s_desc = desc;
        if (this.s_owner.contains(".")) {
            throw new IllegalArgumentException(this.s_owner);
        }
    }
    
    public ObfMapping(final ObfMapping descmap, final String subclass) {
        this(subclass, descmap.s_name, descmap.s_desc);
    }
    
    public static ObfMapping fromDesc(final String s) {
        final int lastDot = s.lastIndexOf(46);
        if (lastDot < 0) {
            return new ObfMapping(s, "", "");
        }
        int sep = s.indexOf(40);
        int sep_end;
        if ((sep_end = sep) < 0) {
            sep = s.indexOf(32);
            sep_end = sep + 1;
        }
        if (sep < 0) {
            sep = s.indexOf(58);
            sep_end = sep + 1;
        }
        if (sep < 0) {
            return new ObfMapping(s.substring(0, lastDot), s.substring(lastDot + 1), "");
        }
        return new ObfMapping(s.substring(0, lastDot), s.substring(lastDot + 1, sep), s.substring(sep_end));
    }
    
    public ObfMapping subclass(final String subclass) {
        return new ObfMapping(this, subclass);
    }
    
    public boolean isClass(final String name) {
        return name.replace('.', '/').equals(this.s_owner);
    }
    
    public boolean matches(final String name, final String desc) {
        return this.s_name.equals(name) && this.s_desc.equals(desc);
    }
    
    public String javaClass() {
        return this.s_owner.replace('/', '.');
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (!(obj instanceof ObfMapping)) {
            return false;
        }
        final ObfMapping desc = (ObfMapping)obj;
        return this.s_owner.equals(desc.s_owner) && this.s_name.equals(desc.s_name) && this.s_desc.equals(desc.s_desc);
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(new Object[] { this.s_desc, this.s_name, this.s_owner });
    }
    
    @Override
    public String toString() {
        if (this.s_name.length() == 0) {
            return "[" + this.s_owner + "]";
        }
        if (this.s_desc.length() == 0) {
            return "[" + this.s_owner + "." + this.s_name + "]";
        }
        return "[" + (this.isMethod() ? this.methodDesc() : this.fieldDesc()) + "]";
    }
    
    public String methodDesc() {
        return this.s_owner + "." + this.s_name + this.s_desc;
    }
    
    public String fieldDesc() {
        return this.s_owner + "." + this.s_name + ":" + this.s_desc;
    }
    
    public boolean isClass() {
        return this.s_name.length() == 0;
    }
    
    public boolean isMethod() {
        return this.s_desc.contains("(");
    }
    
    public boolean isField() {
        return !this.isClass() && !this.isMethod();
    }
    
    public ObfMapping map(final Remapper mapper) {
        if (mapper == null) {
            return this;
        }
        if (this.isMethod()) {
            this.s_name = mapper.mapMethodName(this.s_owner, this.s_name, this.s_desc);
        }
        else if (this.isField()) {
            this.s_name = mapper.mapFieldName(this.s_owner, this.s_name, this.s_desc);
        }
        this.s_owner = mapper.mapType(this.s_owner);
        if (this.isMethod()) {
            this.s_desc = mapper.mapMethodDesc(this.s_desc);
        }
        else if (this.s_desc.length() > 0) {
            this.s_desc = mapper.mapDesc(this.s_desc);
        }
        return this;
    }
    
    public ObfMapping toRuntime() {
        this.map(ObfMapping.mcpMapper);
        return this;
    }
    
    public ObfMapping toClassloading() {
        if (!ObfMapping.obfuscated) {
            this.map(ObfMapping.mcpMapper);
        }
        else if (ObfMapping.obfMapper.isObf(this.s_owner)) {
            this.map(ObfMapping.obfMapper);
        }
        return this;
    }
    
    public ObfMapping copy() {
        return new ObfMapping(this.s_owner, this.s_name, this.s_desc);
    }
    
    static {
        ObfMapping.obfMapper = new ObfRemapper();
        ObfMapping.mcpMapper = null;
        boolean obf = true;
        try {
            obf = (Launch.classLoader.getClassBytes("net.minecraft.world.World") == null);
        }
        catch (final IOException ex) {}
        obfuscated = obf;
    }
    
    public static class ObfRemapper extends Remapper
    {
        private HashMap<String, String> fields;
        private HashMap<String, String> funcs;
        
        public ObfRemapper() {
            this.fields = new HashMap<String, String>();
            this.funcs = new HashMap<String, String>();
            try {
                final Field rawFieldMapsField = FMLDeobfuscatingRemapper.class.getDeclaredField("rawFieldMaps");
                final Field rawMethodMapsField = FMLDeobfuscatingRemapper.class.getDeclaredField("rawMethodMaps");
                rawFieldMapsField.setAccessible(true);
                rawMethodMapsField.setAccessible(true);
                final Map<String, Map<String, String>> rawFieldMaps = (Map<String, Map<String, String>>)rawFieldMapsField.get(FMLDeobfuscatingRemapper.INSTANCE);
                final Map<String, Map<String, String>> rawMethodMaps = (Map<String, Map<String, String>>)rawMethodMapsField.get(FMLDeobfuscatingRemapper.INSTANCE);
                if (rawFieldMaps == null) {
                    throw new IllegalStateException("codechicken.lib.asm.ObfMapping loaded too early. Make sure all references are in or after the asm transformer load stage");
                }
                for (final Map<String, String> map : rawFieldMaps.values()) {
                    for (final Map.Entry<String, String> entry : map.entrySet()) {
                        if (entry.getValue().startsWith("field")) {
                            this.fields.put(entry.getValue(), entry.getKey().substring(0, entry.getKey().indexOf(58)));
                        }
                    }
                }
                for (final Map<String, String> map : rawMethodMaps.values()) {
                    for (final Map.Entry<String, String> entry : map.entrySet()) {
                        if (entry.getValue().startsWith("func")) {
                            this.funcs.put(entry.getValue(), entry.getKey().substring(0, entry.getKey().indexOf(40)));
                        }
                    }
                }
            }
            catch (final Exception e) {
                throw new RuntimeException(e);
            }
        }
        
        public String mapMethodName(final String owner, final String name, final String desc) {
            final String s = this.funcs.get(name);
            return (s == null) ? name : s;
        }
        
        public String mapFieldName(final String owner, final String name, final String desc) {
            final String s = this.fields.get(name);
            return (s == null) ? name : s;
        }
        
        public String map(final String typeName) {
            return FMLDeobfuscatingRemapper.INSTANCE.unmap(typeName);
        }
        
        public String unmap(final String typeName) {
            return FMLDeobfuscatingRemapper.INSTANCE.map(typeName);
        }
        
        public boolean isObf(final String typeName) {
            return !this.map(typeName).equals(typeName) || !this.unmap(typeName).equals(typeName);
        }
    }
    
    public static class MCPRemapper extends Remapper implements LineProcessor<Void>
    {
        private HashMap<String, String> fields;
        private HashMap<String, String> funcs;
        
        public static File[] getConfFiles() {
            final File notchSrg = new File(System.getProperty("net.minecraftforge.gradle.GradleStart.srg.notch-srg"));
            final File csvDir = new File(System.getProperty("net.minecraftforge.gradle.GradleStart.csvDir"));
            if (notchSrg.exists() && csvDir.exists()) {
                final File fieldCsv = new File(csvDir, "fields.csv");
                final File methodCsv = new File(csvDir, "methods.csv");
                if (notchSrg.exists() && fieldCsv.exists() && methodCsv.exists()) {
                    return new File[] { notchSrg, fieldCsv, methodCsv };
                }
            }
            throw new RuntimeException("Failed to grab mappings from GradleStart args.");
        }
        
        public MCPRemapper() {
            this.fields = new HashMap<String, String>();
            this.funcs = new HashMap<String, String>();
            final File[] mappings = getConfFiles();
            try {
                Resources.readLines(mappings[1].toURI().toURL(), Charsets.UTF_8, (LineProcessor)this);
                Resources.readLines(mappings[2].toURI().toURL(), Charsets.UTF_8, (LineProcessor)this);
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
        }
        
        public String mapMethodName(final String owner, final String name, final String desc) {
            final String s = this.funcs.get(name);
            return (s == null) ? name : s;
        }
        
        public String mapFieldName(final String owner, final String name, final String desc) {
            final String s = this.fields.get(name);
            return (s == null) ? name : s;
        }
        
        public boolean processLine(@Nonnull final String line) throws IOException {
            int i = line.indexOf(44);
            final String srg = line.substring(0, i);
            final int i2 = i + 1;
            i = line.indexOf(44, i2);
            final String mcp = line.substring(i2, i);
            (srg.startsWith("func") ? this.funcs : this.fields).put(srg, mcp);
            return true;
        }
        
        public Void getResult() {
            return null;
        }
    }
}
