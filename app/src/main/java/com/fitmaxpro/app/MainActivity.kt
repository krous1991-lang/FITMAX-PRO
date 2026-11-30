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
data class Workout(val name:String,val desc:String,val time:Int,val kcal:Int,val emoji:String)
val data=listOf(Workout("Full Body Burn","No equipment • Total body",18,160,"🔥"),Workout("Six Pack Core","Core strength • Abs",12,95,"⚡"),Workout("Upper Body Power","Chest • Arms • Back",20,180,"💪"),Workout("Leg Day Crusher","Glutes • Quads • Calves",16,145,"🏃"))
@Composable fun App(){
 var tab by remember{mutableIntStateOf(0)}; var chosen by remember{mutableStateOf<Workout?>(null)}
 MaterialTheme(colorScheme=darkColorScheme(background=bg,surface=panel,primary=lime,onPrimary=bg)){
 Surface(Modifier.fillMaxSize(),color=bg){
  if(chosen!=null) Detail(chosen!!){chosen=null}
  else Column {
   Box(Modifier.weight(1f)){ when(tab){0->Home{chosen=it};1->Explore{chosen=it};2->Challenge();else->Profile()} }
   NavigationBar(containerColor=Color(0xFF111923)){ listOf("Home","Workouts","Challenges","Profile").forEachIndexed{i,s-> NavigationBarItem(selected=tab==i,onClick={tab=i},icon={Icon(listOf(Icons.Default.Home,Icons.Default.FitnessCenter,Icons.Default.EmojiEvents,Icons.Default.Person)[i],null)},label={Text(s,fontSize=10.sp)},colors=NavigationBarItemDefaults.colors(selectedIconColor=lime,selectedTextColor=lime,indicatorColor=Color(0xFF34452A),unselectedIconColor=muted,unselectedTextColor=muted))} }
  }
 }}
}
@Composable fun Top(title:String,sub:String){Column(Modifier.padding(22.dp)){Row(verticalAlignment=Alignment.CenterVertically){Text("FITMAX",fontSize=23.sp,fontWeight=FontWeight.Black,color=Color.White);Text(" PRO",fontSize=23.sp,fontWeight=FontWeight.Black,color=lime);Spacer(Modifier.weight(1f));Icon(Icons.Default.NotificationsNone,null,tint=Color.White)};Spacer(Modifier.height(20.dp));Text(sub.uppercase(),color=lime,fontSize=10.sp,fontWeight=FontWeight.Bold,letterSpacing=2.sp);Text(title,color=Color.White,fontSize=28.sp,fontWeight=FontWeight.ExtraBold)}}
@Composable fun Home(open:(Workout)->Unit){Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())){Top("Train hard. Feel great.","Your fitness journey")
Column(Modifier.padding(horizontal=18.dp).fillMaxWidth().background(Brush.linearGradient(listOf(Color(0xFF405A2B),Color(0xFF192A23))),RoundedCornerShape(24.dp)).padding(20.dp)){
Text("TODAY'S PLAN",color=lime,fontWeight=FontWeight.Bold,fontSize=11.sp);Spacer(Modifier.height(8.dp));Text("Build a stronger\nversion of you.",color=Color.White,fontSize=25.sp,fontWeight=FontWeight.ExtraBold);Spacer(Modifier.height(14.dp));Text("18 MIN   •   160 KCAL",color=lime,fontWeight=FontWeight.Bold);Spacer(Modifier.height(15.dp));Button(onClick={open(data[0])},colors=ButtonDefaults.buttonColors(containerColor=lime)){Text("START WORKOUT",color=bg,fontWeight=FontWeight.Black);Icon(Icons.Default.ArrowForward,null,tint=bg)}}
Text("Your activity",color=Color.White,fontSize=18.sp,fontWeight=FontWeight.Bold,modifier=Modifier.padding(22.dp));Row(Modifier.padding(horizontal=18.dp),horizontalArrangement=Arrangement.spacedBy(9.dp)){Metric("🔥","420","KCAL");Metric("⏱","86","MIN");Metric("✓","4","SESSIONS")}
Text("Popular workouts",color=Color.White,fontSize=18.sp,fontWeight=FontWeight.Bold,modifier=Modifier.padding(22.dp));data.take(3).forEach{WorkoutCard(it){open(it)}}}}
@Composable fun Metric(e:String,v:String,l:String){Column(Modifier.weight(1f).background(panel,RoundedCornerShape(16.dp)).padding(12.dp)){Text(e,fontSize=20.sp);Text(v,color=Color.White,fontSize=22.sp,fontWeight=FontWeight.ExtraBold);Text(l,color=muted,fontSize=9.sp)}}
@Composable fun WorkoutCard(w:Workout,click:()->Unit){Row(Modifier.fillMaxWidth().padding(horizontal=18.dp, vertical=5.dp).background(panel,RoundedCornerShape(18.dp)).clickable{click()}.padding(14.dp),verticalAlignment=Alignment.CenterVertically){Box(Modifier.size(58.dp).background(Color(0xFF34452A),RoundedCornerShape(14.dp)),contentAlignment=Alignment.Center){Text(w.emoji,fontSize=28.sp)};Column(Modifier.weight(1f).padding(start=12.dp)){Text(w.name,color=Color.White,fontWeight=FontWeight.Bold);Text(w.desc,color=muted,fontSize=11.sp);Text("${w.time} min  •  ${w.kcal} kcal",color=lime,fontSize=10.sp,fontWeight=FontWeight.Bold)};Icon(Icons.Default.ChevronRight,null,tint=muted)}}
@Composable fun Explore(open:(Workout)->Unit){Column{Top("Find your workout","Choose your focus");Column(Modifier.verticalScroll(rememberScrollState())){data.forEach{WorkoutCard(it){open(it)}}}}}
@Composable fun Challenge(){Column{Top("30-day challenge","Stay consistent");Column(Modifier.padding(18.dp).fillMaxWidth().background(Brush.linearGradient(listOf(Color(0xFF405A2B),panel)),RoundedCornerShape(22.dp)).padding(20.dp)){Text("🏆 THE 30 DAY RESET",color=lime,fontWeight=FontWeight.Bold);Text("Small steps.\nBig results.",color=Color.White,fontSize=28.sp,fontWeight=FontWeight.ExtraBold);Text("A beginner-friendly plan to build a lasting routine.",color=muted);Spacer(Modifier.height(18.dp));Text("YOUR PROGRESS  •  0 / 30 DAYS",color=Color.White,fontSize=11.sp);LinearProgressIndicator(progress={0f},modifier=Modifier.fillMaxWidth().padding(top=8.dp),color=lime)};listOf("Week 1 • Build the habit","Week 2 • Find your rhythm","Week 3 • Get stronger","Week 4 • Finish strong").forEach{Text(it,color=Color.White,modifier=Modifier.padding(horizontal=22.dp,vertical=13.dp))}}}
@Composable fun Profile(){Column{Top("Your profile","Your fitness space");listOf("Personal details","Workout reminders","Units & preferences","Privacy policy","About FITMAX PRO").forEach{Text("$it     ›",color=Color.White,modifier=Modifier.fillMaxWidth().padding(horizontal=18.dp,vertical=5.dp).background(panel,RoundedCornerShape(14.dp)).clickable{}.padding(18.dp))}}}
@Composable fun Detail(w:Workout,back:()->Unit){var sec by remember{mutableIntStateOf(0)};var run by remember{mutableStateOf(false)};LaunchedEffect(run){while(run){delay(1000);sec++}};Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp)){IconButton(onClick=back){Icon(Icons.Default.ArrowBack,null,tint=Color.White)};Box(Modifier.fillMaxWidth().height(190.dp).background(Brush.linearGradient(listOf(Color(0xFF405A2B),panel)),RoundedCornerShape(24.dp)),contentAlignment=Alignment.Center){Text(w.emoji,fontSize=80.sp)};Spacer(Modifier.height(20.dp));Text(w.name,color=Color.White,fontSize=28.sp,fontWeight=FontWeight.ExtraBold);Text(w.desc,color=muted);Spacer(Modifier.height(24.dp));Text("SESSION TIMER",color=lime,fontWeight=FontWeight.Bold);Text("%02d:%02d".format(sec/60,sec%60),color=Color.White,fontSize=52.sp,fontWeight=FontWeight.Black);Row(horizontalArrangement=Arrangement.spacedBy(10.dp)){Button(onClick={run=!run},modifier=Modifier.weight(1f),colors=ButtonDefaults.buttonColors(containerColor=lime)){Text(if(run)"PAUSE" else "START",color=bg)};OutlinedButton(onClick={run=false;sec=0},modifier=Modifier.weight(1f)){Text("RESET",color=Color.White)}};Spacer(Modifier.height(25.dp));Text("WORKOUT GUIDE",color=Color.White,fontSize=18.sp,fontWeight=FontWeight.Bold);listOf("Warm up for 2–3 minutes","Keep a steady, controlled pace","Rest when needed and stay hydrated","Stop if you feel pain or dizziness").forEachIndexed{i,s->Text("${i+1}.  $s",color=muted,modifier=Modifier.padding(vertical=8.dp))};Text("General fitness guidance only. Choose a level that feels safe for you.",color=muted,fontSize=10.sp)}}
