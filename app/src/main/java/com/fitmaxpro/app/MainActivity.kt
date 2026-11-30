package com.fitmaxpro.app
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import kotlinx.coroutines.delay

val bg=Color(0xFF0B1118); val panel=Color(0xFF17232D); val lime=Color(0xFFC7F36B); val muted=Color(0xFF9BAAB6)
class MainActivity:ComponentActivity(){ override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);setContent{ App() }}}
data class Workout(val name:String,val desc:String,val time:Int,val kcal:Int,val emoji:String,val group:String="Full body")
val data=listOf(
 Workout("Full Body Burn","No equipment • Total body",18,160,"🔥","Full body"),
 Workout("Six Pack Core","Core strength • Abs",12,95,"⚡","Abs"),
 Workout("Upper Body Power","Chest • Arms • Back",20,180,"💪","Arms"),
 Workout("Leg Day Crusher","Glutes • Quads • Calves",16,145,"🏃","Legs"),
 Workout("Chest Builder","Push strength • Chest",15,120,"🏋️","Chest"),
 Workout("Back & Posture","Back strength • Posture",16,125,"🧍","Back"),
 Workout("Strong Arms","Biceps • Triceps • Shoulders",14,105,"💪","Arms"),
 Workout("Booty & Legs","Glutes • Thighs",17,135,"🦵","Legs"),
 Workout("Quick Fat Burn","Low-impact cardio",12,100,"⚡","Cardio"),
 Workout("Core Stability","Balance • Deep core",10,80,"🎯","Abs")
)
@Composable fun App(){
 var tab by remember{mutableIntStateOf(0)}; var chosen by remember{mutableStateOf<Workout?>(null)}
 MaterialTheme(colorScheme=darkColorScheme(background=bg,surface=panel,primary=lime,onPrimary=bg)){
 Surface(Modifier.fillMaxSize().statusBarsPadding(),color=bg){
  if(chosen!=null) Detail(chosen!!){chosen=null}
  else Column {
   Box(Modifier.weight(1f)){ when(tab){0->Home{chosen=it};1->Explore{chosen=it};2->Challenge();else->Profile()} }
   NavigationBar(containerColor=Color(0xFF111923)){ listOf("Home","Workouts","Challenges","Profile").forEachIndexed{i,s-> NavigationBarItem(selected=tab==i,onClick={tab=i},icon={Icon(listOf(Icons.Default.Home,Icons.Default.FitnessCenter,Icons.Default.EmojiEvents,Icons.Default.Person)[i],null)},label={Text(s,fontSize=10.sp)},colors=NavigationBarItemDefaults.colors(selectedIconColor=lime,selectedTextColor=lime,indicatorColor=Color(0xFF34452A),unselectedIconColor=muted,unselectedTextColor=muted))} }
  }
 }}
}
@Composable fun SectionTitle(title:String, action:String="VIEW ALL"){Row(Modifier.fillMaxWidth().padding(horizontal=20.dp, vertical=14.dp),verticalAlignment=Alignment.CenterVertically){Text(title,color=Color.White,fontSize=18.sp,fontWeight=FontWeight.Bold);Spacer(Modifier.weight(1f));Text(action,color=lime,fontSize=10.sp,fontWeight=FontWeight.Bold,letterSpacing=1.sp)}}
@Composable fun Top(title:String,sub:String){Column(Modifier.padding(start=22.dp,end=22.dp,top=18.dp,bottom=12.dp)){Row(verticalAlignment=Alignment.CenterVertically){Column{Row(verticalAlignment=Alignment.CenterVertically){Text("FITMAX",fontSize=22.sp,fontWeight=FontWeight.Black,color=Color.White);Text(" PRO",fontSize=22.sp,fontWeight=FontWeight.Black,color=lime)};Text(sub.uppercase(),color=muted,fontSize=9.sp,fontWeight=FontWeight.Bold,letterSpacing=2.sp)};Spacer(Modifier.weight(1f));Box(Modifier.size(42.dp).background(panel,CircleShape),contentAlignment=Alignment.Center){Icon(Icons.Default.NotificationsNone,null,tint=lime)}};Spacer(Modifier.height(15.dp));Text(title,color=Color.White,fontSize=27.sp,fontWeight=FontWeight.ExtraBold,letterSpacing=(-0.5).sp)}}
@Composable fun Home(open:(Workout)->Unit){Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())){
Top("Ready to get stronger?","YOUR DAILY FITNESS")
Column(Modifier.padding(horizontal=18.dp).fillMaxWidth().background(Brush.linearGradient(listOf(Color(0xFF344C27),Color(0xFF1B3029),Color(0xFF17232D))),RoundedCornerShape(26.dp)).padding(20.dp)){
Row(verticalAlignment=Alignment.CenterVertically){Text("TODAY'S FEATURED SESSION",color=lime,fontSize=9.sp,fontWeight=FontWeight.Black,letterSpacing=1.5.sp);Spacer(Modifier.weight(1f));Text("01 / 04",color=Color.White.copy(alpha=.65f),fontSize=10.sp)}
Spacer(Modifier.height(14.dp));Text("FULL BODY\nBURN",color=Color.White,fontSize=31.sp,lineHeight=34.sp,fontWeight=FontWeight.Black);Text("Build strength. Boost energy. Feel unstoppable.",color=Color.White.copy(alpha=.78f),fontSize=12.sp);Spacer(Modifier.height(18.dp))
Row(horizontalArrangement=Arrangement.spacedBy(16.dp)){Text("◷  18 MIN",color=lime,fontSize=11.sp,fontWeight=FontWeight.Bold);Text("🔥  160 KCAL",color=lime,fontSize=11.sp,fontWeight=FontWeight.Bold)}
Spacer(Modifier.height(18.dp));Button(onClick={open(data[0])},modifier=Modifier.fillMaxWidth().height(50.dp),shape=RoundedCornerShape(14.dp),colors=ButtonDefaults.buttonColors(containerColor=lime)){Text("START WORKOUT",color=bg,fontWeight=FontWeight.Black,letterSpacing=1.sp);Spacer(Modifier.width(8.dp));Icon(Icons.Default.ArrowForward,null,tint=bg)}
}
SectionTitle("Your activity","THIS WEEK")
Row(Modifier.padding(horizontal=18.dp),horizontalArrangement=Arrangement.spacedBy(9.dp)){Metric("🔥","420","KCAL",Modifier.weight(1f));Metric("◷","86","MIN",Modifier.weight(1f));Metric("✓","4","SESSIONS",Modifier.weight(1f))}
SectionTitle("Popular workouts")
data.take(3).forEach{WorkoutCard(it){open(it)}}
Spacer(Modifier.height(12.dp))
}}
@Composable fun Metric(e:String,v:String,l:String,modifier:Modifier=Modifier){Column(modifier.background(panel,RoundedCornerShape(17.dp)).border(1.dp,Color.White.copy(alpha=.05f),RoundedCornerShape(17.dp)).padding(13.dp)){Text(e,color=lime,fontSize=18.sp);Spacer(Modifier.height(7.dp));Text(v,color=Color.White,fontSize=22.sp,fontWeight=FontWeight.ExtraBold);Text(l,color=muted,fontSize=9.sp,fontWeight=FontWeight.Bold,letterSpacing=.7.sp)}}
@Composable fun WorkoutCard(w:Workout,click:()->Unit){Row(Modifier.fillMaxWidth().padding(horizontal=18.dp, vertical=5.dp).background(panel,RoundedCornerShape(19.dp)).border(1.dp,Color.White.copy(alpha=.045f),RoundedCornerShape(19.dp)).clickable{click()}.padding(13.dp),verticalAlignment=Alignment.CenterVertically){Box(Modifier.size(60.dp).background(Brush.linearGradient(listOf(Color(0xFF405A2B),Color(0xFF263B31))),RoundedCornerShape(16.dp)),contentAlignment=Alignment.Center){Text(w.emoji,fontSize=28.sp)};Column(Modifier.weight(1f).padding(start=13.dp)){Text(w.name,color=Color.White,fontWeight=FontWeight.Bold,fontSize=14.sp);Spacer(Modifier.height(3.dp));Text(w.desc,color=muted,fontSize=10.sp);Spacer(Modifier.height(7.dp));Row(horizontalArrangement=Arrangement.spacedBy(10.dp)){Text("${w.time} MIN",color=lime,fontSize=9.sp,fontWeight=FontWeight.Bold);Text("${w.kcal} KCAL",color=muted,fontSize=9.sp,fontWeight=FontWeight.Bold)}};Box(Modifier.size(32.dp).background(Color(0xFF26372B),CircleShape),contentAlignment=Alignment.Center){Icon(Icons.Default.ChevronRight,null,tint=lime)}}}
@Composable fun Explore(open:(Workout)->Unit){
 var query by remember{mutableStateOf("")}
 var focus by remember{mutableStateOf("All")}
 val categories=listOf("All","Full body","Abs","Chest","Arms","Back","Legs","Cardio")
 val filtered=data.filter{w->(query.isBlank()||w.name.contains(query,true)||w.desc.contains(query,true)||w.group.contains(query,true))&&(focus=="All"||w.group==focus)}
 Column(Modifier.fillMaxSize()){
  Top("Train every muscle","WORKOUT LIBRARY")
  OutlinedTextField(value=query,onValueChange={query=it},modifier=Modifier.fillMaxWidth().padding(horizontal=18.dp),placeholder={Text("Search exercises or muscle groups",color=muted)},leadingIcon={Icon(Icons.Default.Search,null,tint=lime)},singleLine=true,shape=RoundedCornerShape(15.dp),colors=OutlinedTextFieldDefaults.colors(focusedTextColor=Color.White,unfocusedTextColor=Color.White,focusedBorderColor=lime,unfocusedBorderColor=Color(0xFF34434E),cursorColor=lime))
  SectionTitle("Choose your focus","${categories.size-1} AREAS")
  Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(horizontal=14.dp, vertical=4.dp),horizontalArrangement=Arrangement.spacedBy(7.dp)){categories.forEach{cat->FilterChip(selected=focus==cat,onClick={focus=cat},label={Text(cat)},colors=FilterChipDefaults.filterChipColors(selectedContainerColor=lime,selectedLabelColor=bg,labelColor=muted),border=FilterChipDefaults.filterChipBorder(enabled=true,selected=focus==cat,borderColor=Color(0xFF34434E),selectedBorderColor=lime))}}
  SectionTitle(if(focus=="All")"Popular programs" else "$focus workouts","${filtered.size} SESSIONS")
  Column(Modifier.verticalScroll(rememberScrollState())){if(filtered.isEmpty()){Text("No workouts found. Try another search.",color=muted,modifier=Modifier.padding(24.dp))}else filtered.forEach{WorkoutCard(it){open(it)}}}
 }
}
@Composable fun Challenge(){Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())){Top("Make consistency a habit","YOUR 30-DAY JOURNEY");Column(Modifier.padding(horizontal=18.dp).fillMaxWidth().background(Brush.linearGradient(listOf(Color(0xFF405A2B),Color(0xFF1B3029),panel)),RoundedCornerShape(24.dp)).padding(20.dp)){Text("🏆  THE 30 DAY RESET",color=lime,fontWeight=FontWeight.Black,fontSize=10.sp,letterSpacing=1.sp);Spacer(Modifier.height(10.dp));Text("Small steps.\nBig results.",color=Color.White,fontSize=30.sp,lineHeight=34.sp,fontWeight=FontWeight.Black);Text("A simple path to build a stronger routine.",color=Color.White.copy(alpha=.72f),fontSize=12.sp);Spacer(Modifier.height(22.dp));Row(verticalAlignment=Alignment.CenterVertically){Text("YOUR PROGRESS",color=Color.White,fontSize=10.sp,fontWeight=FontWeight.Bold);Spacer(Modifier.weight(1f));Text("0 / 30 DAYS",color=lime,fontSize=11.sp,fontWeight=FontWeight.Black)};Spacer(Modifier.height(9.dp));LinearProgressIndicator(progress={0f},modifier=Modifier.fillMaxWidth().height(7.dp),color=lime,trackColor=Color.White.copy(alpha=.15f),gapSize=0.dp,drawStopIndicator={})};SectionTitle("Your 4-week roadmap");listOf("01" to "Build the habit","02" to "Find your rhythm","03" to "Get stronger","04" to "Finish strong").forEachIndexed{i,p->Row(Modifier.fillMaxWidth().padding(horizontal=18.dp,vertical=5.dp).background(panel,RoundedCornerShape(16.dp)).padding(15.dp),verticalAlignment=Alignment.CenterVertically){Text(p.first,color=lime,fontSize=19.sp,fontWeight=FontWeight.Black);Column(Modifier.weight(1f).padding(start=14.dp)){Text("WEEK ${i+1}",color=muted,fontSize=9.sp,fontWeight=FontWeight.Bold);Text(p.second,color=Color.White,fontSize=14.sp,fontWeight=FontWeight.Bold)};Icon(Icons.Default.ChevronRight,null,tint=muted)}};Spacer(Modifier.height(20.dp))}}
@Composable fun Profile(){Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())){Top("Your fitness space","PROFILE");Column(Modifier.padding(horizontal=18.dp).fillMaxWidth().background(Brush.linearGradient(listOf(Color(0xFF344C27),panel)),RoundedCornerShape(22.dp)).padding(20.dp)){Row(verticalAlignment=Alignment.CenterVertically){Box(Modifier.size(58.dp).background(Color.White.copy(alpha=.12f),CircleShape),contentAlignment=Alignment.Center){Icon(Icons.Default.Person,null,tint=lime,modifier=Modifier.size(32.dp))};Column(Modifier.padding(start=14.dp)){Text("FITMAX ATHLETE",color=Color.White,fontWeight=FontWeight.Black,fontSize=16.sp);Text("Your journey starts here",color=Color.White.copy(alpha=.7f),fontSize=11.sp)}}};SectionTitle("Preferences");listOf("Personal details","Workout reminders","Units & preferences","Privacy policy","About FITMAX PRO").forEachIndexed{i,s->Row(Modifier.fillMaxWidth().padding(horizontal=18.dp,vertical=4.dp).background(panel,RoundedCornerShape(15.dp)).clickable{}.padding(17.dp),verticalAlignment=Alignment.CenterVertically){Icon(listOf(Icons.Default.Person,Icons.Default.Notifications,Icons.Default.Tune,Icons.Default.Lock,Icons.Default.Info)[i],null,tint=lime);Text(s,color=Color.White,modifier=Modifier.weight(1f).padding(start=13.dp),fontSize=13.sp,fontWeight=FontWeight.Medium);Icon(Icons.Default.ChevronRight,null,tint=muted)}};Spacer(Modifier.height(20.dp))}}
@Composable fun Detail(w:Workout,back:()->Unit){var sec by remember{mutableIntStateOf(0)};var run by remember{mutableStateOf(false)};LaunchedEffect(run){while(run){delay(1000);sec++}};Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp)){IconButton(onClick=back){Icon(Icons.Default.ArrowBack,null,tint=Color.White)};Box(Modifier.fillMaxWidth().height(190.dp).background(Brush.linearGradient(listOf(Color(0xFF405A2B),panel)),RoundedCornerShape(24.dp)),contentAlignment=Alignment.Center){Text(w.emoji,fontSize=80.sp)};Spacer(Modifier.height(20.dp));Text(w.name,color=Color.White,fontSize=28.sp,fontWeight=FontWeight.ExtraBold);Text(w.desc,color=muted);Spacer(Modifier.height(24.dp));Text("SESSION TIMER",color=lime,fontWeight=FontWeight.Bold);Text("%02d:%02d".format(sec/60,sec%60),color=Color.White,fontSize=52.sp,fontWeight=FontWeight.Black);Row(horizontalArrangement=Arrangement.spacedBy(10.dp)){Button(onClick={run=!run},modifier=Modifier.weight(1f),colors=ButtonDefaults.buttonColors(containerColor=lime)){Text(if(run)"PAUSE" else "START",color=bg)};OutlinedButton(onClick={run=false;sec=0},modifier=Modifier.weight(1f)){Text("RESET",color=Color.White)}};Spacer(Modifier.height(25.dp));Text("WORKOUT GUIDE",color=Color.White,fontSize=18.sp,fontWeight=FontWeight.Bold);val steps=when(w.name){ "Full Body Burn"->listOf("March in place — 2 min warm-up","Bodyweight squats — 3 sets of 10","Wall or knee push-ups — 3 sets of 8","Standing knee drives — 3 sets of 20","Glute bridges — 3 sets of 12") ; "Six Pack Core"->listOf("Easy torso rotations — 2 min warm-up","Dead bugs — 3 sets of 10 per side","Bird dogs — 3 sets of 10 per side","Forearm plank — 3 holds of 15–30 sec","Slow mountain climbers — 3 sets of 20") ; "Upper Body Power"->listOf("Arm circles — 2 min warm-up","Wall push-ups — 3 sets of 10","Incline push-ups — 3 sets of 8","Arm raises without weights — 3 sets of 12","Standing shoulder blade squeezes — 3 sets of 12") ; else->listOf("Easy marching — 2 min warm-up","Chair-assisted squats — 3 sets of 10","Reverse lunges with support — 2 sets of 8 per side","Glute bridges — 3 sets of 12","Calf raises — 3 sets of 15") }; steps.forEachIndexed{i,s->
 Row(Modifier.fillMaxWidth().padding(vertical=5.dp).background(panel,RoundedCornerShape(15.dp)).border(1.dp,Color.White.copy(alpha=.04f),RoundedCornerShape(15.dp)).padding(13.dp),verticalAlignment=Alignment.CenterVertically){
  Box(Modifier.size(34.dp).background(Color(0xFF2C402B),CircleShape),contentAlignment=Alignment.Center){Text("${i+1}",color=lime,fontWeight=FontWeight.Black,fontSize=13.sp)}
  Text(s,color=Color.White,fontSize=12.sp,fontWeight=FontWeight.Medium,modifier=Modifier.weight(1f).padding(start=12.dp))
  Icon(Icons.Default.CheckCircleOutline,null,tint=muted)
 }
}
Spacer(Modifier.height(12.dp))
Row(Modifier.fillMaxWidth().background(Color(0xFF1D2A26),RoundedCornerShape(14.dp)).padding(14.dp),verticalAlignment=Alignment.CenterVertically){
 Icon(Icons.Default.Lightbulb,null,tint=lime)
 Text("Move with control, rest when needed, and stop if you feel pain.",color=muted,fontSize=11.sp,modifier=Modifier.padding(start=10.dp))
}
Spacer(Modifier.height(14.dp))
Text("General fitness guidance only. Choose a level that feels safe for you.",color=muted,fontSize=10.sp)}}
