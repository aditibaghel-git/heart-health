package app.hearthealth;

import android.os.Bundle;
import androidx.fragment.app.FragmentTransaction;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.AppInventorCompatActivity;
import com.google.appinventor.components.runtime.Button;
import com.google.appinventor.components.runtime.Component;
import com.google.appinventor.components.runtime.EventDispatcher;
import com.google.appinventor.components.runtime.Form;
import com.google.appinventor.components.runtime.HandlesEventDispatching;
import com.google.appinventor.components.runtime.HorizontalArrangement;
import com.google.appinventor.components.runtime.Label;
import com.google.appinventor.components.runtime.TinyDB;
import com.google.appinventor.components.runtime.VerticalArrangement;
import com.google.appinventor.components.runtime.errors.PermissionException;
import com.google.appinventor.components.runtime.errors.StopBlocksExecution;
import com.google.appinventor.components.runtime.errors.YailRuntimeError;
import com.google.appinventor.components.runtime.util.RetValManager;
import com.google.appinventor.components.runtime.util.RuntimeErrorAlert;
import com.google.youngandroid.runtime;
import gnu.expr.Language;
import gnu.expr.ModuleBody;
import gnu.expr.ModuleInfo;
import gnu.expr.ModuleMethod;
import gnu.kawa.functions.AddOp;
import gnu.kawa.functions.Apply;
import gnu.kawa.functions.Format;
import gnu.kawa.functions.GetNamedPart;
import gnu.kawa.functions.IsEqual;
import gnu.kawa.reflect.Invoke;
import gnu.kawa.reflect.SlotGet;
import gnu.kawa.reflect.SlotSet;
import gnu.lists.Consumer;
import gnu.lists.FString;
import gnu.lists.LList;
import gnu.lists.Pair;
import gnu.lists.PairWithPosition;
import gnu.lists.VoidConsumer;
import gnu.mapping.CallContext;
import gnu.mapping.Environment;
import gnu.mapping.SimpleSymbol;
import gnu.mapping.Symbol;
import gnu.mapping.Values;
import gnu.mapping.WrongType;
import gnu.math.IntNum;
import kawa.lang.Promise;
import kawa.lib.lists;
import kawa.lib.misc;
import kawa.lib.strings;
import kawa.standard.Scheme;

/* compiled from: Screen5.yail */
public class Screen5 extends Form implements Runnable {
    static final SimpleSymbol Lit0 = ((SimpleSymbol) new SimpleSymbol("Screen5").readResolve());
    static final SimpleSymbol Lit1 = ((SimpleSymbol) new SimpleSymbol("getMessage").readResolve());
    static final SimpleSymbol Lit10 = ((SimpleSymbol) new SimpleSymbol("ScreenOrientation").readResolve());
    static final SimpleSymbol Lit100 = ((SimpleSymbol) new SimpleSymbol("HorizontalArrangement12").readResolve());
    static final FString Lit101 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final FString Lit102 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit103 = ((SimpleSymbol) new SimpleSymbol("Button19").readResolve());
    static final FString Lit104 = new FString("com.google.appinventor.components.runtime.Button");
    static final PairWithPosition Lit105;
    static final SimpleSymbol Lit106 = ((SimpleSymbol) new SimpleSymbol("Button19$Click").readResolve());
    static final FString Lit107 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit108 = ((SimpleSymbol) new SimpleSymbol("Button20").readResolve());
    static final FString Lit109 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit11 = ((SimpleSymbol) new SimpleSymbol("ShowListsAsJson").readResolve());
    static final PairWithPosition Lit110;
    static final SimpleSymbol Lit111 = ((SimpleSymbol) new SimpleSymbol("Button20$Click").readResolve());
    static final FString Lit112 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit113 = ((SimpleSymbol) new SimpleSymbol("Button21").readResolve());
    static final FString Lit114 = new FString("com.google.appinventor.components.runtime.Button");
    static final PairWithPosition Lit115;
    static final SimpleSymbol Lit116 = ((SimpleSymbol) new SimpleSymbol("Button21$Click").readResolve());
    static final FString Lit117 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final SimpleSymbol Lit118 = ((SimpleSymbol) new SimpleSymbol("HorizontalArrangement13").readResolve());
    static final FString Lit119 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final SimpleSymbol Lit12 = ((SimpleSymbol) new SimpleSymbol(PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN).readResolve());
    static final FString Lit120 = new FString("com.google.appinventor.components.runtime.Label");
    static final SimpleSymbol Lit121 = ((SimpleSymbol) new SimpleSymbol("Label8").readResolve());
    static final IntNum Lit122;
    static final FString Lit123 = new FString("com.google.appinventor.components.runtime.Label");
    static final FString Lit124 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final SimpleSymbol Lit125 = ((SimpleSymbol) new SimpleSymbol("HorizontalArrangement14").readResolve());
    static final FString Lit126 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final FString Lit127 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit128 = ((SimpleSymbol) new SimpleSymbol("Button22").readResolve());
    static final FString Lit129 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit13 = ((SimpleSymbol) new SimpleSymbol("Sizing").readResolve());
    static final PairWithPosition Lit130;
    static final SimpleSymbol Lit131 = ((SimpleSymbol) new SimpleSymbol("Button22$Click").readResolve());
    static final FString Lit132 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit133 = ((SimpleSymbol) new SimpleSymbol("Button24").readResolve());
    static final FString Lit134 = new FString("com.google.appinventor.components.runtime.Button");
    static final PairWithPosition Lit135;
    static final SimpleSymbol Lit136 = ((SimpleSymbol) new SimpleSymbol("Button24$Click").readResolve());
    static final FString Lit137 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit138 = ((SimpleSymbol) new SimpleSymbol("Button23").readResolve());
    static final FString Lit139 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit14 = ((SimpleSymbol) new SimpleSymbol("Theme").readResolve());
    static final PairWithPosition Lit140;
    static final SimpleSymbol Lit141 = ((SimpleSymbol) new SimpleSymbol("Button23$Click").readResolve());
    static final FString Lit142 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final SimpleSymbol Lit143 = ((SimpleSymbol) new SimpleSymbol("HorizontalArrangement15").readResolve());
    static final FString Lit144 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final FString Lit145 = new FString("com.google.appinventor.components.runtime.Label");
    static final SimpleSymbol Lit146 = ((SimpleSymbol) new SimpleSymbol("Label9").readResolve());
    static final IntNum Lit147;
    static final FString Lit148 = new FString("com.google.appinventor.components.runtime.Label");
    static final FString Lit149 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final SimpleSymbol Lit15 = ((SimpleSymbol) new SimpleSymbol("Title").readResolve());
    static final SimpleSymbol Lit150 = ((SimpleSymbol) new SimpleSymbol("HorizontalArrangement25").readResolve());
    static final FString Lit151 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final FString Lit152 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit153 = ((SimpleSymbol) new SimpleSymbol("Button40").readResolve());
    static final FString Lit154 = new FString("com.google.appinventor.components.runtime.Button");
    static final PairWithPosition Lit155;
    static final SimpleSymbol Lit156 = ((SimpleSymbol) new SimpleSymbol("Button40$Click").readResolve());
    static final FString Lit157 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit158 = ((SimpleSymbol) new SimpleSymbol("Button41").readResolve());
    static final FString Lit159 = new FString("com.google.appinventor.components.runtime.Button");
    static final FString Lit16 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
    static final PairWithPosition Lit160;
    static final SimpleSymbol Lit161 = ((SimpleSymbol) new SimpleSymbol("Button41$Click").readResolve());
    static final FString Lit162 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit163 = ((SimpleSymbol) new SimpleSymbol("Button42").readResolve());
    static final FString Lit164 = new FString("com.google.appinventor.components.runtime.Button");
    static final PairWithPosition Lit165;
    static final SimpleSymbol Lit166 = ((SimpleSymbol) new SimpleSymbol("Label10").readResolve());
    static final SimpleSymbol Lit167 = ((SimpleSymbol) new SimpleSymbol("Button42$Click").readResolve());
    static final FString Lit168 = new FString("com.google.appinventor.components.runtime.Label");
    static final FString Lit169 = new FString("com.google.appinventor.components.runtime.Label");
    static final SimpleSymbol Lit17 = ((SimpleSymbol) new SimpleSymbol("VerticalArrangement2").readResolve());
    static final FString Lit170 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit171 = ((SimpleSymbol) new SimpleSymbol("Button43").readResolve());
    static final IntNum Lit172;
    static final SimpleSymbol Lit173 = ((SimpleSymbol) new SimpleSymbol("Shape").readResolve());
    static final SimpleSymbol Lit174 = ((SimpleSymbol) new SimpleSymbol("TextColor").readResolve());
    static final IntNum Lit175;
    static final FString Lit176 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit177 = ((SimpleSymbol) new SimpleSymbol("StoreValue").readResolve());
    static final PairWithPosition Lit178;
    static final PairWithPosition Lit179;
    static final SimpleSymbol Lit18 = ((SimpleSymbol) new SimpleSymbol("BackgroundColor").readResolve());
    static final SimpleSymbol Lit180 = ((SimpleSymbol) new SimpleSymbol("Button43$Click").readResolve());
    static final FString Lit181 = new FString("com.google.appinventor.components.runtime.TinyDB");
    static final FString Lit182 = new FString("com.google.appinventor.components.runtime.TinyDB");
    static final SimpleSymbol Lit183 = ((SimpleSymbol) new SimpleSymbol("get-simple-name").readResolve());
    static final SimpleSymbol Lit184 = ((SimpleSymbol) new SimpleSymbol("android-log-form").readResolve());
    static final SimpleSymbol Lit185 = ((SimpleSymbol) new SimpleSymbol("add-to-form-environment").readResolve());
    static final SimpleSymbol Lit186 = ((SimpleSymbol) new SimpleSymbol("lookup-in-form-environment").readResolve());
    static final SimpleSymbol Lit187 = ((SimpleSymbol) new SimpleSymbol("is-bound-in-form-environment").readResolve());
    static final SimpleSymbol Lit188 = ((SimpleSymbol) new SimpleSymbol("add-to-global-var-environment").readResolve());
    static final SimpleSymbol Lit189 = ((SimpleSymbol) new SimpleSymbol("add-to-events").readResolve());
    static final IntNum Lit19;
    static final SimpleSymbol Lit190 = ((SimpleSymbol) new SimpleSymbol("add-to-components").readResolve());
    static final SimpleSymbol Lit191 = ((SimpleSymbol) new SimpleSymbol("add-to-global-vars").readResolve());
    static final SimpleSymbol Lit192 = ((SimpleSymbol) new SimpleSymbol("add-to-form-do-after-creation").readResolve());
    static final SimpleSymbol Lit193 = ((SimpleSymbol) new SimpleSymbol("send-error").readResolve());
    static final SimpleSymbol Lit194 = ((SimpleSymbol) new SimpleSymbol("dispatchEvent").readResolve());
    static final SimpleSymbol Lit195 = ((SimpleSymbol) new SimpleSymbol("dispatchGenericEvent").readResolve());
    static final SimpleSymbol Lit196 = ((SimpleSymbol) new SimpleSymbol("lookup-handler").readResolve());
    static final SimpleSymbol Lit197;
    static final SimpleSymbol Lit2 = ((SimpleSymbol) new SimpleSymbol("*the-null-value*").readResolve());
    static final SimpleSymbol Lit20;
    static final SimpleSymbol Lit21 = ((SimpleSymbol) new SimpleSymbol("Height").readResolve());
    static final IntNum Lit22 = IntNum.make(-1100);
    static final SimpleSymbol Lit23 = ((SimpleSymbol) new SimpleSymbol("Width").readResolve());
    static final IntNum Lit24 = IntNum.make(-1100);
    static final FString Lit25 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
    static final FString Lit26 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final SimpleSymbol Lit27 = ((SimpleSymbol) new SimpleSymbol("HorizontalArrangement7").readResolve());
    static final FString Lit28 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final FString Lit29 = new FString("com.google.appinventor.components.runtime.Label");
    static final SimpleSymbol Lit3 = ((SimpleSymbol) new SimpleSymbol("g$value").readResolve());
    static final SimpleSymbol Lit30 = ((SimpleSymbol) new SimpleSymbol("Label3").readResolve());
    static final IntNum Lit31;
    static final SimpleSymbol Lit32 = ((SimpleSymbol) new SimpleSymbol("Text").readResolve());
    static final FString Lit33 = new FString("com.google.appinventor.components.runtime.Label");
    static final FString Lit34 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final SimpleSymbol Lit35 = ((SimpleSymbol) new SimpleSymbol("HorizontalArrangement8").readResolve());
    static final FString Lit36 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final FString Lit37 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit38 = ((SimpleSymbol) new SimpleSymbol("Button11").readResolve());
    static final FString Lit39 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit4 = ((SimpleSymbol) new SimpleSymbol(TinyDB.DEFAULT_NAMESPACE).readResolve());
    static final IntNum Lit40 = IntNum.make(3);
    static final PairWithPosition Lit41;
    static final SimpleSymbol Lit42 = ((SimpleSymbol) new SimpleSymbol("Button11$Click").readResolve());
    static final SimpleSymbol Lit43 = ((SimpleSymbol) new SimpleSymbol("Click").readResolve());
    static final FString Lit44 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit45 = ((SimpleSymbol) new SimpleSymbol("Button12").readResolve());
    static final FString Lit46 = new FString("com.google.appinventor.components.runtime.Button");
    static final IntNum Lit47 = IntNum.make(2);
    static final PairWithPosition Lit48;
    static final SimpleSymbol Lit49 = ((SimpleSymbol) new SimpleSymbol("Button12$Click").readResolve());
    static final SimpleSymbol Lit5 = ((SimpleSymbol) new SimpleSymbol("GetValue").readResolve());
    static final FString Lit50 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit51 = ((SimpleSymbol) new SimpleSymbol("Button13").readResolve());
    static final FString Lit52 = new FString("com.google.appinventor.components.runtime.Button");
    static final IntNum Lit53 = IntNum.make(1);
    static final PairWithPosition Lit54;
    static final SimpleSymbol Lit55 = ((SimpleSymbol) new SimpleSymbol("Button13$Click").readResolve());
    static final FString Lit56 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit57 = ((SimpleSymbol) new SimpleSymbol("Button14").readResolve());
    static final FString Lit58 = new FString("com.google.appinventor.components.runtime.Button");
    static final IntNum Lit59 = IntNum.make(0);
    static final PairWithPosition Lit6;
    static final PairWithPosition Lit60;
    static final SimpleSymbol Lit61 = ((SimpleSymbol) new SimpleSymbol("Button14$Click").readResolve());
    static final FString Lit62 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final SimpleSymbol Lit63 = ((SimpleSymbol) new SimpleSymbol("HorizontalArrangement9").readResolve());
    static final FString Lit64 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final FString Lit65 = new FString("com.google.appinventor.components.runtime.Label");
    static final SimpleSymbol Lit66 = ((SimpleSymbol) new SimpleSymbol("Label5").readResolve());
    static final IntNum Lit67;
    static final FString Lit68 = new FString("com.google.appinventor.components.runtime.Label");
    static final FString Lit69 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final PairWithPosition Lit7;
    static final SimpleSymbol Lit70 = ((SimpleSymbol) new SimpleSymbol("HorizontalArrangement10").readResolve());
    static final FString Lit71 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final FString Lit72 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit73 = ((SimpleSymbol) new SimpleSymbol("Button15").readResolve());
    static final FString Lit74 = new FString("com.google.appinventor.components.runtime.Button");
    static final PairWithPosition Lit75;
    static final SimpleSymbol Lit76 = ((SimpleSymbol) new SimpleSymbol("Button15$Click").readResolve());
    static final FString Lit77 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit78 = ((SimpleSymbol) new SimpleSymbol("Button16").readResolve());
    static final FString Lit79 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit8 = ((SimpleSymbol) new SimpleSymbol("AppName").readResolve());
    static final PairWithPosition Lit80;
    static final SimpleSymbol Lit81 = ((SimpleSymbol) new SimpleSymbol("Button16$Click").readResolve());
    static final FString Lit82 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit83 = ((SimpleSymbol) new SimpleSymbol("Button17").readResolve());
    static final FString Lit84 = new FString("com.google.appinventor.components.runtime.Button");
    static final PairWithPosition Lit85;
    static final SimpleSymbol Lit86 = ((SimpleSymbol) new SimpleSymbol("Button17$Click").readResolve());
    static final FString Lit87 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit88 = ((SimpleSymbol) new SimpleSymbol("Button18").readResolve());
    static final FString Lit89 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit9;
    static final PairWithPosition Lit90;
    static final SimpleSymbol Lit91 = ((SimpleSymbol) new SimpleSymbol("Button18$Click").readResolve());
    static final FString Lit92 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final SimpleSymbol Lit93 = ((SimpleSymbol) new SimpleSymbol("HorizontalArrangement11").readResolve());
    static final FString Lit94 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final FString Lit95 = new FString("com.google.appinventor.components.runtime.Label");
    static final SimpleSymbol Lit96 = ((SimpleSymbol) new SimpleSymbol("Label7").readResolve());
    static final IntNum Lit97;
    static final FString Lit98 = new FString("com.google.appinventor.components.runtime.Label");
    static final FString Lit99 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    public static Screen5 Screen5;
    static final ModuleMethod lambda$Fn1 = null;
    static final ModuleMethod lambda$Fn10 = null;
    static final ModuleMethod lambda$Fn11 = null;
    static final ModuleMethod lambda$Fn12 = null;
    static final ModuleMethod lambda$Fn13 = null;
    static final ModuleMethod lambda$Fn14 = null;
    static final ModuleMethod lambda$Fn15 = null;
    static final ModuleMethod lambda$Fn16 = null;
    static final ModuleMethod lambda$Fn17 = null;
    static final ModuleMethod lambda$Fn18 = null;
    static final ModuleMethod lambda$Fn19 = null;
    static final ModuleMethod lambda$Fn2 = null;
    static final ModuleMethod lambda$Fn20 = null;
    static final ModuleMethod lambda$Fn21 = null;
    static final ModuleMethod lambda$Fn22 = null;
    static final ModuleMethod lambda$Fn23 = null;
    static final ModuleMethod lambda$Fn24 = null;
    static final ModuleMethod lambda$Fn25 = null;
    static final ModuleMethod lambda$Fn26 = null;
    static final ModuleMethod lambda$Fn27 = null;
    static final ModuleMethod lambda$Fn28 = null;
    static final ModuleMethod lambda$Fn29 = null;
    static final ModuleMethod lambda$Fn3 = null;
    static final ModuleMethod lambda$Fn30 = null;
    static final ModuleMethod lambda$Fn31 = null;
    static final ModuleMethod lambda$Fn32 = null;
    static final ModuleMethod lambda$Fn33 = null;
    static final ModuleMethod lambda$Fn34 = null;
    static final ModuleMethod lambda$Fn35 = null;
    static final ModuleMethod lambda$Fn36 = null;
    static final ModuleMethod lambda$Fn37 = null;
    static final ModuleMethod lambda$Fn38 = null;
    static final ModuleMethod lambda$Fn39 = null;
    static final ModuleMethod lambda$Fn4 = null;
    static final ModuleMethod lambda$Fn40 = null;
    static final ModuleMethod lambda$Fn41 = null;
    static final ModuleMethod lambda$Fn42 = null;
    static final ModuleMethod lambda$Fn43 = null;
    static final ModuleMethod lambda$Fn44 = null;
    static final ModuleMethod lambda$Fn45 = null;
    static final ModuleMethod lambda$Fn46 = null;
    static final ModuleMethod lambda$Fn47 = null;
    static final ModuleMethod lambda$Fn48 = null;
    static final ModuleMethod lambda$Fn49 = null;
    static final ModuleMethod lambda$Fn5 = null;
    static final ModuleMethod lambda$Fn50 = null;
    static final ModuleMethod lambda$Fn51 = null;
    static final ModuleMethod lambda$Fn6 = null;
    static final ModuleMethod lambda$Fn7 = null;
    static final ModuleMethod lambda$Fn8 = null;
    static final ModuleMethod lambda$Fn9 = null;
    public Boolean $Stdebug$Mnform$St;
    public final ModuleMethod $define;
    public Button Button11;
    public final ModuleMethod Button11$Click;
    public Button Button12;
    public final ModuleMethod Button12$Click;
    public Button Button13;
    public final ModuleMethod Button13$Click;
    public Button Button14;
    public final ModuleMethod Button14$Click;
    public Button Button15;
    public final ModuleMethod Button15$Click;
    public Button Button16;
    public final ModuleMethod Button16$Click;
    public Button Button17;
    public final ModuleMethod Button17$Click;
    public Button Button18;
    public final ModuleMethod Button18$Click;
    public Button Button19;
    public final ModuleMethod Button19$Click;
    public Button Button20;
    public final ModuleMethod Button20$Click;
    public Button Button21;
    public final ModuleMethod Button21$Click;
    public Button Button22;
    public final ModuleMethod Button22$Click;
    public Button Button23;
    public final ModuleMethod Button23$Click;
    public Button Button24;
    public final ModuleMethod Button24$Click;
    public Button Button40;
    public final ModuleMethod Button40$Click;
    public Button Button41;
    public final ModuleMethod Button41$Click;
    public Button Button42;
    public final ModuleMethod Button42$Click;
    public Button Button43;
    public final ModuleMethod Button43$Click;
    public HorizontalArrangement HorizontalArrangement10;
    public HorizontalArrangement HorizontalArrangement11;
    public HorizontalArrangement HorizontalArrangement12;
    public HorizontalArrangement HorizontalArrangement13;
    public HorizontalArrangement HorizontalArrangement14;
    public HorizontalArrangement HorizontalArrangement15;
    public HorizontalArrangement HorizontalArrangement25;
    public HorizontalArrangement HorizontalArrangement7;
    public HorizontalArrangement HorizontalArrangement8;
    public HorizontalArrangement HorizontalArrangement9;
    public Label Label10;
    public Label Label3;
    public Label Label5;
    public Label Label7;
    public Label Label8;
    public Label Label9;
    public TinyDB TinyDB1;
    public VerticalArrangement VerticalArrangement2;
    public final ModuleMethod add$Mnto$Mncomponents;
    public final ModuleMethod add$Mnto$Mnevents;
    public final ModuleMethod add$Mnto$Mnform$Mndo$Mnafter$Mncreation;
    public final ModuleMethod add$Mnto$Mnform$Mnenvironment;
    public final ModuleMethod add$Mnto$Mnglobal$Mnvar$Mnenvironment;
    public final ModuleMethod add$Mnto$Mnglobal$Mnvars;
    public final ModuleMethod android$Mnlog$Mnform;
    public LList components$Mnto$Mncreate;
    public final ModuleMethod dispatchEvent;
    public final ModuleMethod dispatchGenericEvent;
    public LList events$Mnto$Mnregister;
    public LList form$Mndo$Mnafter$Mncreation;
    public Environment form$Mnenvironment;
    public Symbol form$Mnname$Mnsymbol;
    public final ModuleMethod get$Mnsimple$Mnname;
    public Environment global$Mnvar$Mnenvironment;
    public LList global$Mnvars$Mnto$Mncreate;
    public final ModuleMethod is$Mnbound$Mnin$Mnform$Mnenvironment;
    public final ModuleMethod lookup$Mnhandler;
    public final ModuleMethod lookup$Mnin$Mnform$Mnenvironment;
    public final ModuleMethod onCreate;
    public final ModuleMethod process$Mnexception;
    public final ModuleMethod send$Mnerror;

    static {
        SimpleSymbol simpleSymbol = (SimpleSymbol) new SimpleSymbol("any").readResolve();
        Lit197 = simpleSymbol;
        SimpleSymbol simpleSymbol2 = (SimpleSymbol) new SimpleSymbol(PropertyTypeConstants.PROPERTY_TYPE_TEXT).readResolve();
        Lit9 = simpleSymbol2;
        Lit179 = PairWithPosition.make(simpleSymbol2, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen5.yail", 1216695);
        Lit178 = PairWithPosition.make(simpleSymbol2, PairWithPosition.make(simpleSymbol, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen5.yail", 1216617), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen5.yail", 1216611);
        int[] iArr = new int[2];
        iArr[0] = -1;
        Lit175 = IntNum.make(iArr);
        int[] iArr2 = new int[2];
        iArr2[0] = -16777216;
        Lit172 = IntNum.make(iArr2);
        SimpleSymbol simpleSymbol3 = (SimpleSymbol) new SimpleSymbol("number").readResolve();
        Lit20 = simpleSymbol3;
        Lit165 = PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen5.yail", 1134689), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen5.yail", 1134681);
        Lit160 = PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen5.yail", 1097825), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen5.yail", 1097817);
        Lit155 = PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen5.yail", 1060961), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen5.yail", 1060953);
        int[] iArr3 = new int[2];
        iArr3[0] = -1;
        Lit147 = IntNum.make(iArr3);
        Lit140 = PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen5.yail", 946273), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen5.yail", 946265);
        Lit135 = PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen5.yail", 909409), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen5.yail", 909401);
        Lit130 = PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen5.yail", 872545), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen5.yail", 872537);
        int[] iArr4 = new int[2];
        iArr4[0] = -1;
        Lit122 = IntNum.make(iArr4);
        Lit115 = PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen5.yail", 757857), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen5.yail", 757849);
        Lit110 = PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen5.yail", 720993), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen5.yail", 720985);
        Lit105 = PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen5.yail", 684129), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen5.yail", 684121);
        int[] iArr5 = new int[2];
        iArr5[0] = -1;
        Lit97 = IntNum.make(iArr5);
        Lit90 = PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen5.yail", 569441), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen5.yail", 569433);
        Lit85 = PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen5.yail", 532577), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen5.yail", 532569);
        Lit80 = PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen5.yail", 495713), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen5.yail", 495705);
        Lit75 = PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen5.yail", 458849), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen5.yail", 458841);
        int[] iArr6 = new int[2];
        iArr6[0] = -1;
        Lit67 = IntNum.make(iArr6);
        Lit60 = PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen5.yail", 344161), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen5.yail", 344153);
        Lit54 = PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen5.yail", 307297), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen5.yail", 307289);
        Lit48 = PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen5.yail", 270433), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen5.yail", 270425);
        Lit41 = PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen5.yail", 233569), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen5.yail", 233561);
        int[] iArr7 = new int[2];
        iArr7[0] = -1;
        Lit31 = IntNum.make(iArr7);
        int[] iArr8 = new int[2];
        iArr8[0] = -1791950947;
        Lit19 = IntNum.make(iArr8);
        Lit7 = PairWithPosition.make(simpleSymbol2, PairWithPosition.make(simpleSymbol, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen5.yail", 32869), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen5.yail", 32863);
        Lit6 = PairWithPosition.make(simpleSymbol2, PairWithPosition.make(simpleSymbol, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen5.yail", 32869), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen5.yail", 32863);
    }

    public Screen5() {
        ModuleInfo.register(this);
        frame frame2 = new frame();
        frame2.$main = this;
        this.get$Mnsimple$Mnname = new ModuleMethod(frame2, 1, Lit183, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.onCreate = new ModuleMethod(frame2, 2, "onCreate", FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.android$Mnlog$Mnform = new ModuleMethod(frame2, 3, Lit184, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.add$Mnto$Mnform$Mnenvironment = new ModuleMethod(frame2, 4, Lit185, 8194);
        this.lookup$Mnin$Mnform$Mnenvironment = new ModuleMethod(frame2, 5, Lit186, 8193);
        this.is$Mnbound$Mnin$Mnform$Mnenvironment = new ModuleMethod(frame2, 7, Lit187, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.add$Mnto$Mnglobal$Mnvar$Mnenvironment = new ModuleMethod(frame2, 8, Lit188, 8194);
        this.add$Mnto$Mnevents = new ModuleMethod(frame2, 9, Lit189, 8194);
        this.add$Mnto$Mncomponents = new ModuleMethod(frame2, 10, Lit190, 16388);
        this.add$Mnto$Mnglobal$Mnvars = new ModuleMethod(frame2, 11, Lit191, 8194);
        this.add$Mnto$Mnform$Mndo$Mnafter$Mncreation = new ModuleMethod(frame2, 12, Lit192, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.send$Mnerror = new ModuleMethod(frame2, 13, Lit193, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.process$Mnexception = new ModuleMethod(frame2, 14, "process-exception", FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.dispatchEvent = new ModuleMethod(frame2, 15, Lit194, 16388);
        this.dispatchGenericEvent = new ModuleMethod(frame2, 16, Lit195, 16388);
        this.lookup$Mnhandler = new ModuleMethod(frame2, 17, Lit196, 8194);
        ModuleMethod moduleMethod = new ModuleMethod(frame2, 18, (Object) null, 0);
        moduleMethod.setProperty("source-location", "/tmp/runtime11893479402639036096.scm:634");
        lambda$Fn1 = moduleMethod;
        this.$define = new ModuleMethod(frame2, 19, "$define", 0);
        lambda$Fn2 = new ModuleMethod(frame2, 20, (Object) null, 0);
        lambda$Fn3 = new ModuleMethod(frame2, 21, (Object) null, 0);
        lambda$Fn4 = new ModuleMethod(frame2, 22, (Object) null, 0);
        lambda$Fn5 = new ModuleMethod(frame2, 23, (Object) null, 0);
        lambda$Fn6 = new ModuleMethod(frame2, 24, (Object) null, 0);
        lambda$Fn7 = new ModuleMethod(frame2, 25, (Object) null, 0);
        lambda$Fn8 = new ModuleMethod(frame2, 26, (Object) null, 0);
        lambda$Fn9 = new ModuleMethod(frame2, 27, (Object) null, 0);
        this.Button11$Click = new ModuleMethod(frame2, 28, Lit42, 0);
        lambda$Fn10 = new ModuleMethod(frame2, 29, (Object) null, 0);
        lambda$Fn11 = new ModuleMethod(frame2, 30, (Object) null, 0);
        this.Button12$Click = new ModuleMethod(frame2, 31, Lit49, 0);
        lambda$Fn12 = new ModuleMethod(frame2, 32, (Object) null, 0);
        lambda$Fn13 = new ModuleMethod(frame2, 33, (Object) null, 0);
        this.Button13$Click = new ModuleMethod(frame2, 34, Lit55, 0);
        lambda$Fn14 = new ModuleMethod(frame2, 35, (Object) null, 0);
        lambda$Fn15 = new ModuleMethod(frame2, 36, (Object) null, 0);
        this.Button14$Click = new ModuleMethod(frame2, 37, Lit61, 0);
        lambda$Fn16 = new ModuleMethod(frame2, 38, (Object) null, 0);
        lambda$Fn17 = new ModuleMethod(frame2, 39, (Object) null, 0);
        lambda$Fn18 = new ModuleMethod(frame2, 40, (Object) null, 0);
        lambda$Fn19 = new ModuleMethod(frame2, 41, (Object) null, 0);
        this.Button15$Click = new ModuleMethod(frame2, 42, Lit76, 0);
        lambda$Fn20 = new ModuleMethod(frame2, 43, (Object) null, 0);
        lambda$Fn21 = new ModuleMethod(frame2, 44, (Object) null, 0);
        this.Button16$Click = new ModuleMethod(frame2, 45, Lit81, 0);
        lambda$Fn22 = new ModuleMethod(frame2, 46, (Object) null, 0);
        lambda$Fn23 = new ModuleMethod(frame2, 47, (Object) null, 0);
        this.Button17$Click = new ModuleMethod(frame2, 48, Lit86, 0);
        lambda$Fn24 = new ModuleMethod(frame2, 49, (Object) null, 0);
        lambda$Fn25 = new ModuleMethod(frame2, 50, (Object) null, 0);
        this.Button18$Click = new ModuleMethod(frame2, 51, Lit91, 0);
        lambda$Fn26 = new ModuleMethod(frame2, 52, (Object) null, 0);
        lambda$Fn27 = new ModuleMethod(frame2, 53, (Object) null, 0);
        lambda$Fn28 = new ModuleMethod(frame2, 54, (Object) null, 0);
        lambda$Fn29 = new ModuleMethod(frame2, 55, (Object) null, 0);
        this.Button19$Click = new ModuleMethod(frame2, 56, Lit106, 0);
        lambda$Fn30 = new ModuleMethod(frame2, 57, (Object) null, 0);
        lambda$Fn31 = new ModuleMethod(frame2, 58, (Object) null, 0);
        this.Button20$Click = new ModuleMethod(frame2, 59, Lit111, 0);
        lambda$Fn32 = new ModuleMethod(frame2, 60, (Object) null, 0);
        lambda$Fn33 = new ModuleMethod(frame2, 61, (Object) null, 0);
        this.Button21$Click = new ModuleMethod(frame2, 62, Lit116, 0);
        lambda$Fn34 = new ModuleMethod(frame2, 63, (Object) null, 0);
        lambda$Fn35 = new ModuleMethod(frame2, 64, (Object) null, 0);
        lambda$Fn36 = new ModuleMethod(frame2, 65, (Object) null, 0);
        lambda$Fn37 = new ModuleMethod(frame2, 66, (Object) null, 0);
        this.Button22$Click = new ModuleMethod(frame2, 67, Lit131, 0);
        lambda$Fn38 = new ModuleMethod(frame2, 68, (Object) null, 0);
        lambda$Fn39 = new ModuleMethod(frame2, 69, (Object) null, 0);
        this.Button24$Click = new ModuleMethod(frame2, 70, Lit136, 0);
        lambda$Fn40 = new ModuleMethod(frame2, 71, (Object) null, 0);
        lambda$Fn41 = new ModuleMethod(frame2, 72, (Object) null, 0);
        this.Button23$Click = new ModuleMethod(frame2, 73, Lit141, 0);
        lambda$Fn42 = new ModuleMethod(frame2, 74, (Object) null, 0);
        lambda$Fn43 = new ModuleMethod(frame2, 75, (Object) null, 0);
        lambda$Fn44 = new ModuleMethod(frame2, 76, (Object) null, 0);
        lambda$Fn45 = new ModuleMethod(frame2, 77, (Object) null, 0);
        this.Button40$Click = new ModuleMethod(frame2, 78, Lit156, 0);
        lambda$Fn46 = new ModuleMethod(frame2, 79, (Object) null, 0);
        lambda$Fn47 = new ModuleMethod(frame2, 80, (Object) null, 0);
        this.Button41$Click = new ModuleMethod(frame2, 81, Lit161, 0);
        lambda$Fn48 = new ModuleMethod(frame2, 82, (Object) null, 0);
        lambda$Fn49 = new ModuleMethod(frame2, 83, (Object) null, 0);
        this.Button42$Click = new ModuleMethod(frame2, 84, Lit167, 0);
        lambda$Fn50 = new ModuleMethod(frame2, 85, (Object) null, 0);
        lambda$Fn51 = new ModuleMethod(frame2, 86, (Object) null, 0);
        this.Button43$Click = new ModuleMethod(frame2, 87, Lit180, 0);
    }

    public Object lookupInFormEnvironment(Symbol symbol) {
        return lookupInFormEnvironment(symbol, Boolean.FALSE);
    }

    public void run() {
        CallContext instance = CallContext.getInstance();
        Consumer consumer = instance.consumer;
        instance.consumer = VoidConsumer.instance;
        try {
            run(instance);
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        ModuleBody.runCleanup(instance, th, consumer);
    }

    public final void run(CallContext $ctx) {
        Consumer $result = $ctx.consumer;
        runtime.$instance.run();
        this.$Stdebug$Mnform$St = Boolean.FALSE;
        SimpleSymbol simpleSymbol = Lit0;
        this.form$Mnenvironment = Environment.make(misc.symbol$To$String(simpleSymbol));
        FString stringAppend = strings.stringAppend(misc.symbol$To$String(simpleSymbol), "-global-vars");
        this.global$Mnvar$Mnenvironment = Environment.make(stringAppend == null ? null : stringAppend.toString());
        Screen5 = null;
        this.form$Mnname$Mnsymbol = simpleSymbol;
        this.events$Mnto$Mnregister = LList.Empty;
        this.components$Mnto$Mncreate = LList.Empty;
        this.global$Mnvars$Mnto$Mncreate = LList.Empty;
        this.form$Mndo$Mnafter$Mncreation = LList.Empty;
        runtime.$instance.run();
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit3, runtime.callComponentMethod(Lit4, Lit5, LList.list2("value", "empty"), Lit6)), $result);
        } else {
            addToGlobalVars(Lit3, lambda$Fn2);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            SimpleSymbol simpleSymbol2 = Lit8;
            SimpleSymbol simpleSymbol3 = Lit9;
            runtime.setAndCoerceProperty$Ex(simpleSymbol, simpleSymbol2, "hd", simpleSymbol3);
            runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit10, "unspecified", simpleSymbol3);
            runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit11, Boolean.TRUE, Lit12);
            runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit13, "Responsive", simpleSymbol3);
            runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit14, "Classic", simpleSymbol3);
            Values.writeValues(runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit15, "Survey", simpleSymbol3), $result);
        } else {
            addToFormDoAfterCreation(new Promise(lambda$Fn3));
        }
        this.VerticalArrangement2 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(simpleSymbol, Lit16, Lit17, lambda$Fn4), $result);
        } else {
            addToComponents(simpleSymbol, Lit25, Lit17, lambda$Fn5);
        }
        this.HorizontalArrangement7 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit17, Lit26, Lit27, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit17, Lit28, Lit27, Boolean.FALSE);
        }
        this.Label3 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit27, Lit29, Lit30, lambda$Fn6), $result);
        } else {
            addToComponents(Lit27, Lit33, Lit30, lambda$Fn7);
        }
        this.HorizontalArrangement8 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit17, Lit34, Lit35, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit17, Lit36, Lit35, Boolean.FALSE);
        }
        this.Button11 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit35, Lit37, Lit38, lambda$Fn8), $result);
        } else {
            addToComponents(Lit35, Lit39, Lit38, lambda$Fn9);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit42, this.Button11$Click);
        } else {
            addToFormEnvironment(Lit42, this.Button11$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button11", "Click");
        } else {
            addToEvents(Lit38, Lit43);
        }
        this.Button12 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit35, Lit44, Lit45, lambda$Fn10), $result);
        } else {
            addToComponents(Lit35, Lit46, Lit45, lambda$Fn11);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit49, this.Button12$Click);
        } else {
            addToFormEnvironment(Lit49, this.Button12$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button12", "Click");
        } else {
            addToEvents(Lit45, Lit43);
        }
        this.Button13 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit35, Lit50, Lit51, lambda$Fn12), $result);
        } else {
            addToComponents(Lit35, Lit52, Lit51, lambda$Fn13);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit55, this.Button13$Click);
        } else {
            addToFormEnvironment(Lit55, this.Button13$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button13", "Click");
        } else {
            addToEvents(Lit51, Lit43);
        }
        this.Button14 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit35, Lit56, Lit57, lambda$Fn14), $result);
        } else {
            addToComponents(Lit35, Lit58, Lit57, lambda$Fn15);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit61, this.Button14$Click);
        } else {
            addToFormEnvironment(Lit61, this.Button14$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button14", "Click");
        } else {
            addToEvents(Lit57, Lit43);
        }
        this.HorizontalArrangement9 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit17, Lit62, Lit63, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit17, Lit64, Lit63, Boolean.FALSE);
        }
        this.Label5 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit63, Lit65, Lit66, lambda$Fn16), $result);
        } else {
            addToComponents(Lit63, Lit68, Lit66, lambda$Fn17);
        }
        this.HorizontalArrangement10 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit17, Lit69, Lit70, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit17, Lit71, Lit70, Boolean.FALSE);
        }
        this.Button15 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit70, Lit72, Lit73, lambda$Fn18), $result);
        } else {
            addToComponents(Lit70, Lit74, Lit73, lambda$Fn19);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit76, this.Button15$Click);
        } else {
            addToFormEnvironment(Lit76, this.Button15$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button15", "Click");
        } else {
            addToEvents(Lit73, Lit43);
        }
        this.Button16 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit70, Lit77, Lit78, lambda$Fn20), $result);
        } else {
            addToComponents(Lit70, Lit79, Lit78, lambda$Fn21);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit81, this.Button16$Click);
        } else {
            addToFormEnvironment(Lit81, this.Button16$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button16", "Click");
        } else {
            addToEvents(Lit78, Lit43);
        }
        this.Button17 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit70, Lit82, Lit83, lambda$Fn22), $result);
        } else {
            addToComponents(Lit70, Lit84, Lit83, lambda$Fn23);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit86, this.Button17$Click);
        } else {
            addToFormEnvironment(Lit86, this.Button17$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button17", "Click");
        } else {
            addToEvents(Lit83, Lit43);
        }
        this.Button18 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit70, Lit87, Lit88, lambda$Fn24), $result);
        } else {
            addToComponents(Lit70, Lit89, Lit88, lambda$Fn25);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit91, this.Button18$Click);
        } else {
            addToFormEnvironment(Lit91, this.Button18$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button18", "Click");
        } else {
            addToEvents(Lit88, Lit43);
        }
        this.HorizontalArrangement11 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit17, Lit92, Lit93, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit17, Lit94, Lit93, Boolean.FALSE);
        }
        this.Label7 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit93, Lit95, Lit96, lambda$Fn26), $result);
        } else {
            addToComponents(Lit93, Lit98, Lit96, lambda$Fn27);
        }
        this.HorizontalArrangement12 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit17, Lit99, Lit100, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit17, Lit101, Lit100, Boolean.FALSE);
        }
        this.Button19 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit100, Lit102, Lit103, lambda$Fn28), $result);
        } else {
            addToComponents(Lit100, Lit104, Lit103, lambda$Fn29);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit106, this.Button19$Click);
        } else {
            addToFormEnvironment(Lit106, this.Button19$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button19", "Click");
        } else {
            addToEvents(Lit103, Lit43);
        }
        this.Button20 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit100, Lit107, Lit108, lambda$Fn30), $result);
        } else {
            addToComponents(Lit100, Lit109, Lit108, lambda$Fn31);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit111, this.Button20$Click);
        } else {
            addToFormEnvironment(Lit111, this.Button20$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button20", "Click");
        } else {
            addToEvents(Lit108, Lit43);
        }
        this.Button21 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit100, Lit112, Lit113, lambda$Fn32), $result);
        } else {
            addToComponents(Lit100, Lit114, Lit113, lambda$Fn33);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit116, this.Button21$Click);
        } else {
            addToFormEnvironment(Lit116, this.Button21$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button21", "Click");
        } else {
            addToEvents(Lit113, Lit43);
        }
        this.HorizontalArrangement13 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit17, Lit117, Lit118, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit17, Lit119, Lit118, Boolean.FALSE);
        }
        this.Label8 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit118, Lit120, Lit121, lambda$Fn34), $result);
        } else {
            addToComponents(Lit118, Lit123, Lit121, lambda$Fn35);
        }
        this.HorizontalArrangement14 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit17, Lit124, Lit125, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit17, Lit126, Lit125, Boolean.FALSE);
        }
        this.Button22 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit125, Lit127, Lit128, lambda$Fn36), $result);
        } else {
            addToComponents(Lit125, Lit129, Lit128, lambda$Fn37);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit131, this.Button22$Click);
        } else {
            addToFormEnvironment(Lit131, this.Button22$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button22", "Click");
        } else {
            addToEvents(Lit128, Lit43);
        }
        this.Button24 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit125, Lit132, Lit133, lambda$Fn38), $result);
        } else {
            addToComponents(Lit125, Lit134, Lit133, lambda$Fn39);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit136, this.Button24$Click);
        } else {
            addToFormEnvironment(Lit136, this.Button24$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button24", "Click");
        } else {
            addToEvents(Lit133, Lit43);
        }
        this.Button23 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit125, Lit137, Lit138, lambda$Fn40), $result);
        } else {
            addToComponents(Lit125, Lit139, Lit138, lambda$Fn41);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit141, this.Button23$Click);
        } else {
            addToFormEnvironment(Lit141, this.Button23$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button23", "Click");
        } else {
            addToEvents(Lit138, Lit43);
        }
        this.HorizontalArrangement15 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit17, Lit142, Lit143, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit17, Lit144, Lit143, Boolean.FALSE);
        }
        this.Label9 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit143, Lit145, Lit146, lambda$Fn42), $result);
        } else {
            addToComponents(Lit143, Lit148, Lit146, lambda$Fn43);
        }
        this.HorizontalArrangement25 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit17, Lit149, Lit150, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit17, Lit151, Lit150, Boolean.FALSE);
        }
        this.Button40 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit150, Lit152, Lit153, lambda$Fn44), $result);
        } else {
            addToComponents(Lit150, Lit154, Lit153, lambda$Fn45);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit156, this.Button40$Click);
        } else {
            addToFormEnvironment(Lit156, this.Button40$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button40", "Click");
        } else {
            addToEvents(Lit153, Lit43);
        }
        this.Button41 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit150, Lit157, Lit158, lambda$Fn46), $result);
        } else {
            addToComponents(Lit150, Lit159, Lit158, lambda$Fn47);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit161, this.Button41$Click);
        } else {
            addToFormEnvironment(Lit161, this.Button41$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button41", "Click");
        } else {
            addToEvents(Lit158, Lit43);
        }
        this.Button42 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit150, Lit162, Lit163, lambda$Fn48), $result);
        } else {
            addToComponents(Lit150, Lit164, Lit163, lambda$Fn49);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit167, this.Button42$Click);
        } else {
            addToFormEnvironment(Lit167, this.Button42$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button42", "Click");
        } else {
            addToEvents(Lit163, Lit43);
        }
        this.Label10 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit17, Lit168, Lit166, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit17, Lit169, Lit166, Boolean.FALSE);
        }
        this.Button43 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit17, Lit170, Lit171, lambda$Fn50), $result);
        } else {
            addToComponents(Lit17, Lit176, Lit171, lambda$Fn51);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit180, this.Button43$Click);
        } else {
            addToFormEnvironment(Lit180, this.Button43$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button43", "Click");
        } else {
            addToEvents(Lit171, Lit43);
        }
        this.TinyDB1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(simpleSymbol, Lit181, Lit4, Boolean.FALSE), $result);
        } else {
            addToComponents(simpleSymbol, Lit182, Lit4, Boolean.FALSE);
        }
        runtime.initRuntime();
    }

    static Object lambda3() {
        return runtime.callComponentMethod(Lit4, Lit5, LList.list2("value", "empty"), Lit7);
    }

    static Object lambda4() {
        SimpleSymbol simpleSymbol = Lit0;
        SimpleSymbol simpleSymbol2 = Lit8;
        SimpleSymbol simpleSymbol3 = Lit9;
        runtime.setAndCoerceProperty$Ex(simpleSymbol, simpleSymbol2, "hd", simpleSymbol3);
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit10, "unspecified", simpleSymbol3);
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit11, Boolean.TRUE, Lit12);
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit13, "Responsive", simpleSymbol3);
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit14, "Classic", simpleSymbol3);
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit15, "Survey", simpleSymbol3);
    }

    static Object lambda5() {
        SimpleSymbol simpleSymbol = Lit17;
        SimpleSymbol simpleSymbol2 = Lit18;
        IntNum intNum = Lit19;
        SimpleSymbol simpleSymbol3 = Lit20;
        runtime.setAndCoerceProperty$Ex(simpleSymbol, simpleSymbol2, intNum, simpleSymbol3);
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit21, Lit22, simpleSymbol3);
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit23, Lit24, simpleSymbol3);
    }

    static Object lambda6() {
        SimpleSymbol simpleSymbol = Lit17;
        SimpleSymbol simpleSymbol2 = Lit18;
        IntNum intNum = Lit19;
        SimpleSymbol simpleSymbol3 = Lit20;
        runtime.setAndCoerceProperty$Ex(simpleSymbol, simpleSymbol2, intNum, simpleSymbol3);
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit21, Lit22, simpleSymbol3);
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit23, Lit24, simpleSymbol3);
    }

    static Object lambda7() {
        SimpleSymbol simpleSymbol = Lit30;
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit18, Lit31, Lit20);
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit32, "Do you feel shortness of breath or difficulty breathing?", Lit9);
    }

    static Object lambda8() {
        SimpleSymbol simpleSymbol = Lit30;
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit18, Lit31, Lit20);
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit32, "Do you feel shortness of breath or difficulty breathing?", Lit9);
    }

    static Object lambda10() {
        return runtime.setAndCoerceProperty$Ex(Lit38, Lit32, "Yes", Lit9);
    }

    static Object lambda9() {
        return runtime.setAndCoerceProperty$Ex(Lit38, Lit32, "Yes", Lit9);
    }

    public Object Button11$Click() {
        runtime.setThisForm();
        SimpleSymbol simpleSymbol = Lit3;
        return runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(AddOp.$Pl, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(simpleSymbol, runtime.$Stthe$Mnnull$Mnvalue$St), Lit40), Lit41, "+"));
    }

    static Object lambda11() {
        return runtime.setAndCoerceProperty$Ex(Lit45, Lit32, "Sometimes", Lit9);
    }

    static Object lambda12() {
        return runtime.setAndCoerceProperty$Ex(Lit45, Lit32, "Sometimes", Lit9);
    }

    public Object Button12$Click() {
        runtime.setThisForm();
        SimpleSymbol simpleSymbol = Lit3;
        return runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(AddOp.$Pl, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(simpleSymbol, runtime.$Stthe$Mnnull$Mnvalue$St), Lit47), Lit48, "+"));
    }

    static Object lambda13() {
        return runtime.setAndCoerceProperty$Ex(Lit51, Lit32, "Rarely", Lit9);
    }

    static Object lambda14() {
        return runtime.setAndCoerceProperty$Ex(Lit51, Lit32, "Rarely", Lit9);
    }

    public Object Button13$Click() {
        runtime.setThisForm();
        SimpleSymbol simpleSymbol = Lit3;
        return runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(AddOp.$Pl, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(simpleSymbol, runtime.$Stthe$Mnnull$Mnvalue$St), Lit53), Lit54, "+"));
    }

    static Object lambda15() {
        return runtime.setAndCoerceProperty$Ex(Lit57, Lit32, "No", Lit9);
    }

    static Object lambda16() {
        return runtime.setAndCoerceProperty$Ex(Lit57, Lit32, "No", Lit9);
    }

    public Object Button14$Click() {
        runtime.setThisForm();
        SimpleSymbol simpleSymbol = Lit3;
        return runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(AddOp.$Pl, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(simpleSymbol, runtime.$Stthe$Mnnull$Mnvalue$St), Lit59), Lit60, "+"));
    }

    static Object lambda17() {
        SimpleSymbol simpleSymbol = Lit66;
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit18, Lit67, Lit20);
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit32, "Have you experienced nausea, indigestion, heartburn \n or abdominal pain?", Lit9);
    }

    static Object lambda18() {
        SimpleSymbol simpleSymbol = Lit66;
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit18, Lit67, Lit20);
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit32, "Have you experienced nausea, indigestion, heartburn \n or abdominal pain?", Lit9);
    }

    static Object lambda19() {
        return runtime.setAndCoerceProperty$Ex(Lit73, Lit32, "Yes", Lit9);
    }

    static Object lambda20() {
        return runtime.setAndCoerceProperty$Ex(Lit73, Lit32, "Yes", Lit9);
    }

    public Object Button15$Click() {
        runtime.setThisForm();
        SimpleSymbol simpleSymbol = Lit3;
        return runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(AddOp.$Pl, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(simpleSymbol, runtime.$Stthe$Mnnull$Mnvalue$St), Lit40), Lit75, "+"));
    }

    static Object lambda21() {
        return runtime.setAndCoerceProperty$Ex(Lit78, Lit32, "Sometimes", Lit9);
    }

    static Object lambda22() {
        return runtime.setAndCoerceProperty$Ex(Lit78, Lit32, "Sometimes", Lit9);
    }

    public Object Button16$Click() {
        runtime.setThisForm();
        SimpleSymbol simpleSymbol = Lit3;
        return runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(AddOp.$Pl, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(simpleSymbol, runtime.$Stthe$Mnnull$Mnvalue$St), Lit47), Lit80, "+"));
    }

    static Object lambda23() {
        return runtime.setAndCoerceProperty$Ex(Lit83, Lit32, "Rarely", Lit9);
    }

    static Object lambda24() {
        return runtime.setAndCoerceProperty$Ex(Lit83, Lit32, "Rarely", Lit9);
    }

    public Object Button17$Click() {
        runtime.setThisForm();
        SimpleSymbol simpleSymbol = Lit3;
        return runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(AddOp.$Pl, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(simpleSymbol, runtime.$Stthe$Mnnull$Mnvalue$St), Lit53), Lit85, "+"));
    }

    static Object lambda25() {
        return runtime.setAndCoerceProperty$Ex(Lit88, Lit32, "No", Lit9);
    }

    static Object lambda26() {
        return runtime.setAndCoerceProperty$Ex(Lit88, Lit32, "No", Lit9);
    }

    public Object Button18$Click() {
        runtime.setThisForm();
        SimpleSymbol simpleSymbol = Lit3;
        return runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(AddOp.$Pl, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(simpleSymbol, runtime.$Stthe$Mnnull$Mnvalue$St), Lit59), Lit90, "+"));
    }

    static Object lambda27() {
        SimpleSymbol simpleSymbol = Lit96;
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit18, Lit97, Lit20);
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit32, "Do you smoke?", Lit9);
    }

    static Object lambda28() {
        SimpleSymbol simpleSymbol = Lit96;
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit18, Lit97, Lit20);
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit32, "Do you smoke?", Lit9);
    }

    static Object lambda29() {
        return runtime.setAndCoerceProperty$Ex(Lit103, Lit32, "Currently", Lit9);
    }

    static Object lambda30() {
        return runtime.setAndCoerceProperty$Ex(Lit103, Lit32, "Currently", Lit9);
    }

    public Object Button19$Click() {
        runtime.setThisForm();
        SimpleSymbol simpleSymbol = Lit3;
        return runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(AddOp.$Pl, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(simpleSymbol, runtime.$Stthe$Mnnull$Mnvalue$St), Lit47), Lit105, "+"));
    }

    static Object lambda31() {
        return runtime.setAndCoerceProperty$Ex(Lit108, Lit32, "Earlier", Lit9);
    }

    static Object lambda32() {
        return runtime.setAndCoerceProperty$Ex(Lit108, Lit32, "Earlier", Lit9);
    }

    public Object Button20$Click() {
        runtime.setThisForm();
        SimpleSymbol simpleSymbol = Lit3;
        return runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(AddOp.$Pl, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(simpleSymbol, runtime.$Stthe$Mnnull$Mnvalue$St), Lit53), Lit110, "+"));
    }

    static Object lambda33() {
        return runtime.setAndCoerceProperty$Ex(Lit113, Lit32, "Never", Lit9);
    }

    static Object lambda34() {
        return runtime.setAndCoerceProperty$Ex(Lit113, Lit32, "Never", Lit9);
    }

    public Object Button21$Click() {
        runtime.setThisForm();
        SimpleSymbol simpleSymbol = Lit3;
        return runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(AddOp.$Pl, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(simpleSymbol, runtime.$Stthe$Mnnull$Mnvalue$St), Lit59), Lit115, "+"));
    }

    static Object lambda35() {
        SimpleSymbol simpleSymbol = Lit121;
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit18, Lit122, Lit20);
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit32, "Do you have high cholestrol?", Lit9);
    }

    static Object lambda36() {
        SimpleSymbol simpleSymbol = Lit121;
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit18, Lit122, Lit20);
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit32, "Do you have high cholestrol?", Lit9);
    }

    static Object lambda37() {
        return runtime.setAndCoerceProperty$Ex(Lit128, Lit32, "Yes", Lit9);
    }

    static Object lambda38() {
        return runtime.setAndCoerceProperty$Ex(Lit128, Lit32, "Yes", Lit9);
    }

    public Object Button22$Click() {
        runtime.setThisForm();
        SimpleSymbol simpleSymbol = Lit3;
        return runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(AddOp.$Pl, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(simpleSymbol, runtime.$Stthe$Mnnull$Mnvalue$St), Lit47), Lit130, "+"));
    }

    static Object lambda39() {
        return runtime.setAndCoerceProperty$Ex(Lit133, Lit32, "Don't know", Lit9);
    }

    static Object lambda40() {
        return runtime.setAndCoerceProperty$Ex(Lit133, Lit32, "Don't know", Lit9);
    }

    public Object Button24$Click() {
        runtime.setThisForm();
        SimpleSymbol simpleSymbol = Lit3;
        return runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(AddOp.$Pl, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(simpleSymbol, runtime.$Stthe$Mnnull$Mnvalue$St), Lit53), Lit135, "+"));
    }

    static Object lambda41() {
        return runtime.setAndCoerceProperty$Ex(Lit138, Lit32, "No", Lit9);
    }

    static Object lambda42() {
        return runtime.setAndCoerceProperty$Ex(Lit138, Lit32, "No", Lit9);
    }

    public Object Button23$Click() {
        runtime.setThisForm();
        SimpleSymbol simpleSymbol = Lit3;
        return runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(AddOp.$Pl, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(simpleSymbol, runtime.$Stthe$Mnnull$Mnvalue$St), Lit59), Lit140, "+"));
    }

    static Object lambda43() {
        SimpleSymbol simpleSymbol = Lit146;
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit18, Lit147, Lit20);
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit32, "What is your systolic blood pressure?", Lit9);
    }

    static Object lambda44() {
        SimpleSymbol simpleSymbol = Lit146;
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit18, Lit147, Lit20);
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit32, "What is your systolic blood pressure?", Lit9);
    }

    static Object lambda45() {
        return runtime.setAndCoerceProperty$Ex(Lit153, Lit32, "> 120 (High)", Lit9);
    }

    static Object lambda46() {
        return runtime.setAndCoerceProperty$Ex(Lit153, Lit32, "> 120 (High)", Lit9);
    }

    public Object Button40$Click() {
        runtime.setThisForm();
        SimpleSymbol simpleSymbol = Lit3;
        return runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(AddOp.$Pl, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(simpleSymbol, runtime.$Stthe$Mnnull$Mnvalue$St), Lit47), Lit155, "+"));
    }

    static Object lambda47() {
        return runtime.setAndCoerceProperty$Ex(Lit158, Lit32, "< 90 (Low)", Lit9);
    }

    static Object lambda48() {
        return runtime.setAndCoerceProperty$Ex(Lit158, Lit32, "< 90 (Low)", Lit9);
    }

    public Object Button41$Click() {
        runtime.setThisForm();
        SimpleSymbol simpleSymbol = Lit3;
        return runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(AddOp.$Pl, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(simpleSymbol, runtime.$Stthe$Mnnull$Mnvalue$St), Lit53), Lit160, "+"));
    }

    static Object lambda49() {
        return runtime.setAndCoerceProperty$Ex(Lit163, Lit32, "90-120 (Normal)", Lit9);
    }

    static Object lambda50() {
        return runtime.setAndCoerceProperty$Ex(Lit163, Lit32, "90-120 (Normal)", Lit9);
    }

    public Object Button42$Click() {
        runtime.setThisForm();
        SimpleSymbol simpleSymbol = Lit3;
        runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(AddOp.$Pl, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(simpleSymbol, runtime.$Stthe$Mnnull$Mnvalue$St), Lit59), Lit165, "+"));
        return runtime.setAndCoerceProperty$Ex(Lit166, Lit32, runtime.lookupGlobalVarInCurrentFormEnvironment(simpleSymbol, runtime.$Stthe$Mnnull$Mnvalue$St), Lit9);
    }

    static Object lambda51() {
        SimpleSymbol simpleSymbol = Lit171;
        SimpleSymbol simpleSymbol2 = Lit18;
        IntNum intNum = Lit172;
        SimpleSymbol simpleSymbol3 = Lit20;
        runtime.setAndCoerceProperty$Ex(simpleSymbol, simpleSymbol2, intNum, simpleSymbol3);
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit173, Lit40, simpleSymbol3);
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit32, "Next", Lit9);
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit174, Lit175, simpleSymbol3);
    }

    static Object lambda52() {
        SimpleSymbol simpleSymbol = Lit171;
        SimpleSymbol simpleSymbol2 = Lit18;
        IntNum intNum = Lit172;
        SimpleSymbol simpleSymbol3 = Lit20;
        runtime.setAndCoerceProperty$Ex(simpleSymbol, simpleSymbol2, intNum, simpleSymbol3);
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit173, Lit40, simpleSymbol3);
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit32, "Next", Lit9);
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit174, Lit175, simpleSymbol3);
    }

    public Object Button43$Click() {
        runtime.setThisForm();
        runtime.callComponentMethod(Lit4, Lit177, LList.list2("value1", runtime.lookupGlobalVarInCurrentFormEnvironment(Lit3, runtime.$Stthe$Mnnull$Mnvalue$St)), Lit178);
        return runtime.callYailPrimitive(runtime.open$Mnanother$Mnscreen, LList.list1("Screen6"), Lit179, "open another screen");
    }

    /* compiled from: Screen5.yail */
    public class frame extends ModuleBody {
        Screen5 $main;

        public int match1(ModuleMethod moduleMethod, Object obj, CallContext callContext) {
            switch (moduleMethod.selector) {
                case 1:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 2:
                    if (!(obj instanceof Screen5)) {
                        return -786431;
                    }
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 3:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 5:
                    if (!(obj instanceof Symbol)) {
                        return -786431;
                    }
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 7:
                    if (!(obj instanceof Symbol)) {
                        return -786431;
                    }
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 12:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 13:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 14:
                    if (!(obj instanceof Screen5)) {
                        return -786431;
                    }
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                default:
                    return super.match1(moduleMethod, obj, callContext);
            }
        }

        public int match2(ModuleMethod moduleMethod, Object obj, Object obj2, CallContext callContext) {
            switch (moduleMethod.selector) {
                case 4:
                    if (!(obj instanceof Symbol)) {
                        return -786431;
                    }
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 5:
                    if (!(obj instanceof Symbol)) {
                        return -786431;
                    }
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 8:
                    if (!(obj instanceof Symbol)) {
                        return -786431;
                    }
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 9:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 11:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 17:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                default:
                    return super.match2(moduleMethod, obj, obj2, callContext);
            }
        }

        public int match4(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3, Object obj4, CallContext callContext) {
            switch (moduleMethod.selector) {
                case 10:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.value3 = obj3;
                    callContext.value4 = obj4;
                    callContext.proc = moduleMethod;
                    callContext.pc = 4;
                    return 0;
                case 15:
                    if (!(obj instanceof Screen5)) {
                        return -786431;
                    }
                    callContext.value1 = obj;
                    if (!(obj2 instanceof Component)) {
                        return -786430;
                    }
                    callContext.value2 = obj2;
                    if (!(obj3 instanceof String)) {
                        return -786429;
                    }
                    callContext.value3 = obj3;
                    if (!(obj4 instanceof String)) {
                        return -786428;
                    }
                    callContext.value4 = obj4;
                    callContext.proc = moduleMethod;
                    callContext.pc = 4;
                    return 0;
                case 16:
                    if (!(obj instanceof Screen5)) {
                        return -786431;
                    }
                    callContext.value1 = obj;
                    if (!(obj2 instanceof Component)) {
                        return -786430;
                    }
                    callContext.value2 = obj2;
                    if (!(obj3 instanceof String)) {
                        return -786429;
                    }
                    callContext.value3 = obj3;
                    callContext.value4 = obj4;
                    callContext.proc = moduleMethod;
                    callContext.pc = 4;
                    return 0;
                default:
                    return super.match4(moduleMethod, obj, obj2, obj3, obj4, callContext);
            }
        }

        public Object apply1(ModuleMethod moduleMethod, Object obj) {
            switch (moduleMethod.selector) {
                case 1:
                    return this.$main.getSimpleName(obj);
                case 2:
                    try {
                        this.$main.onCreate((Bundle) obj);
                        return Values.empty;
                    } catch (ClassCastException e) {
                        throw new WrongType(e, "onCreate", 1, obj);
                    }
                case 3:
                    this.$main.androidLogForm(obj);
                    return Values.empty;
                case 5:
                    try {
                        return this.$main.lookupInFormEnvironment((Symbol) obj);
                    } catch (ClassCastException e2) {
                        throw new WrongType(e2, "lookup-in-form-environment", 1, obj);
                    }
                case 7:
                    try {
                        return this.$main.isBoundInFormEnvironment((Symbol) obj) ? Boolean.TRUE : Boolean.FALSE;
                    } catch (ClassCastException e3) {
                        throw new WrongType(e3, "is-bound-in-form-environment", 1, obj);
                    }
                case 12:
                    this.$main.addToFormDoAfterCreation(obj);
                    return Values.empty;
                case 13:
                    this.$main.sendError(obj);
                    return Values.empty;
                case 14:
                    this.$main.processException(obj);
                    return Values.empty;
                default:
                    return super.apply1(moduleMethod, obj);
            }
        }

        public Object apply4(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3, Object obj4) {
            boolean z = true;
            switch (moduleMethod.selector) {
                case 10:
                    this.$main.addToComponents(obj, obj2, obj3, obj4);
                    return Values.empty;
                case 15:
                    try {
                        try {
                            try {
                                try {
                                    return this.$main.dispatchEvent((Component) obj, (String) obj2, (String) obj3, (Object[]) obj4) ? Boolean.TRUE : Boolean.FALSE;
                                } catch (ClassCastException e) {
                                    throw new WrongType(e, "dispatchEvent", 4, obj4);
                                }
                            } catch (ClassCastException e2) {
                                throw new WrongType(e2, "dispatchEvent", 3, obj3);
                            }
                        } catch (ClassCastException e3) {
                            throw new WrongType(e3, "dispatchEvent", 2, obj2);
                        }
                    } catch (ClassCastException e4) {
                        throw new WrongType(e4, "dispatchEvent", 1, obj);
                    }
                case 16:
                    Screen5 screen5 = this.$main;
                    try {
                        Component component = (Component) obj;
                        try {
                            String str = (String) obj2;
                            try {
                                if (obj3 == Boolean.FALSE) {
                                    z = false;
                                }
                                try {
                                    screen5.dispatchGenericEvent(component, str, z, (Object[]) obj4);
                                    return Values.empty;
                                } catch (ClassCastException e5) {
                                    throw new WrongType(e5, "dispatchGenericEvent", 4, obj4);
                                }
                            } catch (ClassCastException e6) {
                                throw new WrongType(e6, "dispatchGenericEvent", 3, obj3);
                            }
                        } catch (ClassCastException e7) {
                            throw new WrongType(e7, "dispatchGenericEvent", 2, obj2);
                        }
                    } catch (ClassCastException e8) {
                        throw new WrongType(e8, "dispatchGenericEvent", 1, obj);
                    }
                default:
                    return super.apply4(moduleMethod, obj, obj2, obj3, obj4);
            }
        }

        public Object apply2(ModuleMethod moduleMethod, Object obj, Object obj2) {
            switch (moduleMethod.selector) {
                case 4:
                    try {
                        this.$main.addToFormEnvironment((Symbol) obj, obj2);
                        return Values.empty;
                    } catch (ClassCastException e) {
                        throw new WrongType(e, "add-to-form-environment", 1, obj);
                    }
                case 5:
                    try {
                        return this.$main.lookupInFormEnvironment((Symbol) obj, obj2);
                    } catch (ClassCastException e2) {
                        throw new WrongType(e2, "lookup-in-form-environment", 1, obj);
                    }
                case 8:
                    try {
                        this.$main.addToGlobalVarEnvironment((Symbol) obj, obj2);
                        return Values.empty;
                    } catch (ClassCastException e3) {
                        throw new WrongType(e3, "add-to-global-var-environment", 1, obj);
                    }
                case 9:
                    this.$main.addToEvents(obj, obj2);
                    return Values.empty;
                case 11:
                    this.$main.addToGlobalVars(obj, obj2);
                    return Values.empty;
                case 17:
                    return this.$main.lookupHandler(obj, obj2);
                default:
                    return super.apply2(moduleMethod, obj, obj2);
            }
        }

        public Object apply0(ModuleMethod moduleMethod) {
            switch (moduleMethod.selector) {
                case 18:
                    return Screen5.lambda2();
                case 19:
                    this.$main.$define();
                    return Values.empty;
                case 20:
                    return Screen5.lambda3();
                case 21:
                    return Screen5.lambda4();
                case 22:
                    return Screen5.lambda5();
                case 23:
                    return Screen5.lambda6();
                case 24:
                    return Screen5.lambda7();
                case 25:
                    return Screen5.lambda8();
                case 26:
                    return Screen5.lambda9();
                case 27:
                    return Screen5.lambda10();
                case 28:
                    return this.$main.Button11$Click();
                case 29:
                    return Screen5.lambda11();
                case 30:
                    return Screen5.lambda12();
                case 31:
                    return this.$main.Button12$Click();
                case 32:
                    return Screen5.lambda13();
                case 33:
                    return Screen5.lambda14();
                case 34:
                    return this.$main.Button13$Click();
                case 35:
                    return Screen5.lambda15();
                case 36:
                    return Screen5.lambda16();
                case 37:
                    return this.$main.Button14$Click();
                case 38:
                    return Screen5.lambda17();
                case 39:
                    return Screen5.lambda18();
                case 40:
                    return Screen5.lambda19();
                case 41:
                    return Screen5.lambda20();
                case 42:
                    return this.$main.Button15$Click();
                case 43:
                    return Screen5.lambda21();
                case 44:
                    return Screen5.lambda22();
                case 45:
                    return this.$main.Button16$Click();
                case 46:
                    return Screen5.lambda23();
                case 47:
                    return Screen5.lambda24();
                case 48:
                    return this.$main.Button17$Click();
                case 49:
                    return Screen5.lambda25();
                case 50:
                    return Screen5.lambda26();
                case 51:
                    return this.$main.Button18$Click();
                case 52:
                    return Screen5.lambda27();
                case 53:
                    return Screen5.lambda28();
                case 54:
                    return Screen5.lambda29();
                case 55:
                    return Screen5.lambda30();
                case 56:
                    return this.$main.Button19$Click();
                case 57:
                    return Screen5.lambda31();
                case 58:
                    return Screen5.lambda32();
                case 59:
                    return this.$main.Button20$Click();
                case 60:
                    return Screen5.lambda33();
                case 61:
                    return Screen5.lambda34();
                case 62:
                    return this.$main.Button21$Click();
                case 63:
                    return Screen5.lambda35();
                case 64:
                    return Screen5.lambda36();
                case 65:
                    return Screen5.lambda37();
                case 66:
                    return Screen5.lambda38();
                case 67:
                    return this.$main.Button22$Click();
                case 68:
                    return Screen5.lambda39();
                case 69:
                    return Screen5.lambda40();
                case 70:
                    return this.$main.Button24$Click();
                case 71:
                    return Screen5.lambda41();
                case 72:
                    return Screen5.lambda42();
                case 73:
                    return this.$main.Button23$Click();
                case 74:
                    return Screen5.lambda43();
                case 75:
                    return Screen5.lambda44();
                case 76:
                    return Screen5.lambda45();
                case 77:
                    return Screen5.lambda46();
                case 78:
                    return this.$main.Button40$Click();
                case 79:
                    return Screen5.lambda47();
                case 80:
                    return Screen5.lambda48();
                case 81:
                    return this.$main.Button41$Click();
                case 82:
                    return Screen5.lambda49();
                case 83:
                    return Screen5.lambda50();
                case 84:
                    return this.$main.Button42$Click();
                case 85:
                    return Screen5.lambda51();
                case 86:
                    return Screen5.lambda52();
                case 87:
                    return this.$main.Button43$Click();
                default:
                    return super.apply0(moduleMethod);
            }
        }

        public int match0(ModuleMethod moduleMethod, CallContext callContext) {
            switch (moduleMethod.selector) {
                case 18:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 19:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                case 50:
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                case 69:
                case 70:
                case 71:
                case 72:
                case 73:
                case 74:
                case 75:
                case 76:
                case 77:
                case 78:
                case 79:
                case 80:
                case 81:
                case 82:
                case 83:
                case 84:
                case 85:
                case 86:
                case 87:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                default:
                    return super.match0(moduleMethod, callContext);
            }
        }
    }

    public String getSimpleName(Object object) {
        return object.getClass().getSimpleName();
    }

    public void onCreate(Bundle icicle) {
        AppInventorCompatActivity.setClassicModeFromYail(true);
        super.onCreate(icicle);
    }

    public void androidLogForm(Object message) {
    }

    public void addToFormEnvironment(Symbol name, Object object) {
        androidLogForm(Format.formatToString(0, "Adding ~A to env ~A with value ~A", name, this.form$Mnenvironment, object));
        this.form$Mnenvironment.put(name, object);
    }

    public Object lookupInFormEnvironment(Symbol name, Object default$Mnvalue) {
        Environment environment = this.form$Mnenvironment;
        boolean x = true & ((environment == null ? 1 : 0) + 1);
        if (!x ? !x : !environment.isBound(name)) {
            return default$Mnvalue;
        }
        return this.form$Mnenvironment.get(name);
    }

    public boolean isBoundInFormEnvironment(Symbol name) {
        return this.form$Mnenvironment.isBound(name);
    }

    public void addToGlobalVarEnvironment(Symbol name, Object object) {
        androidLogForm(Format.formatToString(0, "Adding ~A to env ~A with value ~A", name, this.global$Mnvar$Mnenvironment, object));
        this.global$Mnvar$Mnenvironment.put(name, object);
    }

    public void addToEvents(Object component$Mnname, Object event$Mnname) {
        this.events$Mnto$Mnregister = lists.cons(lists.cons(component$Mnname, event$Mnname), this.events$Mnto$Mnregister);
    }

    public void addToComponents(Object container$Mnname, Object component$Mntype, Object component$Mnname, Object init$Mnthunk) {
        this.components$Mnto$Mncreate = lists.cons(LList.list4(container$Mnname, component$Mntype, component$Mnname, init$Mnthunk), this.components$Mnto$Mncreate);
    }

    public void addToGlobalVars(Object var, Object val$Mnthunk) {
        this.global$Mnvars$Mnto$Mncreate = lists.cons(LList.list2(var, val$Mnthunk), this.global$Mnvars$Mnto$Mncreate);
    }

    public void addToFormDoAfterCreation(Object thunk) {
        this.form$Mndo$Mnafter$Mncreation = lists.cons(thunk, this.form$Mndo$Mnafter$Mncreation);
    }

    public void sendError(Object error) {
        RetValManager.sendError(error == null ? null : error.toString());
    }

    public void processException(Object ex) {
        Object apply1 = Scheme.applyToArgs.apply1(GetNamedPart.getNamedPart.apply2(ex, Lit1));
        RuntimeErrorAlert.alert(this, apply1 == null ? null : apply1.toString(), ex instanceof YailRuntimeError ? ((YailRuntimeError) ex).getErrorType() : "Runtime Error", "End Application");
    }

    public boolean dispatchEvent(Component componentObject, String registeredComponentName, String eventName, Object[] args) {
        SimpleSymbol registeredObject = misc.string$To$Symbol(registeredComponentName);
        if (!isBoundInFormEnvironment(registeredObject)) {
            EventDispatcher.unregisterEventForDelegation(this, registeredComponentName, eventName);
            return false;
        } else if (lookupInFormEnvironment(registeredObject) != componentObject) {
            return false;
        } else {
            boolean x = true;
            try {
                Scheme.apply.apply2(lookupHandler(registeredComponentName, eventName), LList.makeList(args, 0));
                return true;
            } catch (StopBlocksExecution e) {
                StopBlocksExecution exception = e;
                return false;
            } catch (PermissionException e2) {
                PermissionException exception2 = e2;
                exception2.printStackTrace();
                if (this != componentObject) {
                    x = false;
                }
                if (!x ? !x : !IsEqual.apply(eventName, "PermissionNeeded")) {
                    PermissionDenied(componentObject, eventName, exception2.getPermissionNeeded());
                    return false;
                }
                processException(exception2);
                return false;
            } catch (Throwable th) {
                Throwable exception3 = th;
                androidLogForm(exception3.getMessage());
                exception3.printStackTrace();
                processException(exception3);
                return false;
            }
        }
    }

    public void dispatchGenericEvent(Component componentObject, String eventName, boolean notAlreadyHandled, Object[] args) {
        boolean x = false;
        Object handler = lookupInFormEnvironment(misc.string$To$Symbol(strings.stringAppend("any$", getSimpleName(componentObject), "$", eventName)));
        if (handler != Boolean.FALSE) {
            try {
                Scheme.apply.apply2(handler, lists.cons(componentObject, lists.cons(notAlreadyHandled ? Boolean.TRUE : Boolean.FALSE, LList.makeList(args, 0))));
            } catch (StopBlocksExecution e) {
                StopBlocksExecution exception = e;
            } catch (PermissionException e2) {
                PermissionException exception2 = e2;
                exception2.printStackTrace();
                if (this == componentObject) {
                    x = true;
                }
                if (!x ? !x : !IsEqual.apply(eventName, "PermissionNeeded")) {
                    PermissionDenied(componentObject, eventName, exception2.getPermissionNeeded());
                } else {
                    processException(exception2);
                }
            } catch (Throwable th) {
                Throwable exception3 = th;
                androidLogForm(exception3.getMessage());
                exception3.printStackTrace();
                processException(exception3);
            }
        }
    }

    public Object lookupHandler(Object componentName, Object eventName) {
        String str = null;
        String obj = componentName == null ? null : componentName.toString();
        if (eventName != null) {
            str = eventName.toString();
        }
        return lookupInFormEnvironment(misc.string$To$Symbol(EventDispatcher.makeFullEventName(obj, str)));
    }

    public void $define() {
        int i;
        Object arg0;
        Object arg02;
        Object arg03;
        WrongType wrongType;
        Object var;
        Object apply1;
        Object component$Mnname;
        Language.setDefaults(Scheme.getInstance());
        try {
            run();
        } catch (Exception exception) {
            Exception exception2 = exception;
            androidLogForm(exception2.getMessage());
            processException(exception2);
        }
        Screen5 = this;
        addToFormEnvironment(Lit0, this);
        Object obj = this.events$Mnto$Mnregister;
        Object components = obj;
        Object arg04 = obj;
        while (true) {
            i = -2;
            if (arg04 == LList.Empty) {
                try {
                    break;
                } catch (ClassCastException e) {
                    throw new WrongType(e, "arg0", -2, arg0);
                } catch (ClassCastException e2) {
                    throw new WrongType(e2, "arg0", -2, arg02);
                } catch (ClassCastException e3) {
                    throw new WrongType(e3, "lookup-in-form-environment", 0, apply1);
                } catch (ClassCastException e4) {
                    throw new WrongType(e4, "add-to-form-environment", 0, component$Mnname);
                } catch (ClassCastException e5) {
                    throw new WrongType(e5, "arg0", i, arg03);
                } catch (ClassCastException e6) {
                    throw new WrongType(e6, "add-to-global-var-environment", 0, var);
                } catch (YailRuntimeError exception3) {
                    Object obj2 = components;
                    processException(exception3);
                    return;
                }
            } else {
                try {
                    Pair arg05 = (Pair) arg04;
                    Object event$Mninfo = arg05.getCar();
                    Object apply12 = lists.car.apply1(event$Mninfo);
                    String obj3 = apply12 == null ? null : apply12.toString();
                    Object apply13 = lists.cdr.apply1(event$Mninfo);
                    EventDispatcher.registerEventForDelegation(this, obj3, apply13 == null ? null : apply13.toString());
                    arg04 = arg05.getCdr();
                } catch (ClassCastException e7) {
                    throw new WrongType(e7, "arg0", -2, arg04);
                }
            }
        }
        components = lists.reverse(this.components$Mnto$Mncreate);
        addToGlobalVars(Lit2, lambda$Fn1);
        arg0 = lists.reverse(this.form$Mndo$Mnafter$Mncreation);
        while (arg0 != LList.Empty) {
            Pair arg06 = (Pair) arg0;
            misc.force(arg06.getCar());
            arg0 = arg06.getCdr();
            i = -2;
        }
        Object var$Mnval = null;
        arg02 = components;
        while (arg02 != LList.Empty) {
            Pair arg07 = (Pair) arg02;
            Object component$Mninfo = arg07.getCar();
            Object apply14 = lists.caddr.apply1(component$Mninfo);
            lists.cadddr.apply1(component$Mninfo);
            Object component$Mntype = lists.cadr.apply1(component$Mninfo);
            apply1 = lists.car.apply1(component$Mninfo);
            component$Mnname = apply14;
            Object obj4 = apply1;
            Object component$Mnobject = Invoke.make.apply2(component$Mntype, lookupInFormEnvironment((Symbol) apply1));
            SlotSet.set$Mnfield$Ex.apply3(this, component$Mnname, component$Mnobject);
            addToFormEnvironment((Symbol) component$Mnname, component$Mnobject);
            arg02 = arg07.getCdr();
            Pair pair = arg07;
            var$Mnval = component$Mninfo;
            i = -2;
        }
        arg03 = lists.reverse(this.global$Mnvars$Mnto$Mncreate);
        while (arg03 != LList.Empty) {
            Pair arg08 = (Pair) arg03;
            var$Mnval = arg08.getCar();
            var = lists.car.apply1(var$Mnval);
            addToGlobalVarEnvironment((Symbol) var, Scheme.applyToArgs.apply1(lists.cadr.apply1(var$Mnval)));
            arg03 = arg08.getCdr();
            Pair pair2 = arg08;
        }
        Object component$Mndescriptors = components;
        Object arg09 = component$Mndescriptors;
        while (arg09 != LList.Empty) {
            try {
                Pair arg010 = (Pair) arg09;
                Object component$Mninfo2 = arg010.getCar();
                lists.caddr.apply1(component$Mninfo2);
                Object obj5 = var$Mnval;
                var$Mnval = lists.cadddr.apply1(component$Mninfo2);
                if (var$Mnval != Boolean.FALSE) {
                    Scheme.applyToArgs.apply1(var$Mnval);
                }
                arg09 = arg010.getCdr();
            } catch (ClassCastException e8) {
                wrongType = new WrongType(e8, "arg0", i, arg09);
                throw wrongType;
            }
        }
        Object arg011 = component$Mndescriptors;
        while (arg011 != LList.Empty) {
            try {
                Pair arg012 = (Pair) arg011;
                Object component$Mninfo3 = arg012.getCar();
                Object apply15 = lists.caddr.apply1(component$Mninfo3);
                lists.cadddr.apply1(component$Mninfo3);
                Object obj6 = var$Mnval;
                var$Mnval = apply15;
                callInitialize(SlotGet.field.apply2(this, var$Mnval));
                arg011 = arg012.getCdr();
            } catch (ClassCastException e9) {
                wrongType = new WrongType(e9, "arg0", i, arg011);
                throw wrongType;
            }
        }
        Object obj7 = components;
    }

    public static SimpleSymbol lambda1symbolAppend$V(Object[] argsArray) {
        Object symbols = LList.makeList(argsArray, 0);
        Apply apply = Scheme.apply;
        ModuleMethod moduleMethod = strings.string$Mnappend;
        Object result = LList.Empty;
        Object arg0 = symbols;
        while (arg0 != LList.Empty) {
            try {
                Pair arg02 = (Pair) arg0;
                Object cdr = arg02.getCdr();
                Object car = arg02.getCar();
                try {
                    result = Pair.make(misc.symbol$To$String((Symbol) car), result);
                    arg0 = cdr;
                } catch (ClassCastException e) {
                    throw new WrongType(e, "symbol->string", 1, car);
                }
            } catch (ClassCastException e2) {
                throw new WrongType(e2, "arg0", -2, arg0);
            }
        }
        Object apply2 = apply.apply2(moduleMethod, LList.reverseInPlace(result));
        try {
            return misc.string$To$Symbol((CharSequence) apply2);
        } catch (ClassCastException e3) {
            throw new WrongType(e3, "string->symbol", 1, apply2);
        }
    }

    static Object lambda2() {
        return null;
    }
}
