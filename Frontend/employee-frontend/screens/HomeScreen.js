import { Text, View, TextInput, TouchableOpacity, ImageBackground, Image, Alert,ScrollView } from 'react-native';
import Toast from 'react-native-toast-message'
import {  useState } from 'react';
import { styles } from '../styles';       
import { Calendar } from 'react-native-calendars';
import { Modal } from 'react-native';

import { updateAttendence } from '../api/authApi';

export default function HomeScreen({ navigation, route }) {
  const{token, homeData }= route.params
  const emp = homeData.data  
  const [empData, setEmpData] = useState(emp);
  const [date, setdate] = useState(new Date().toISOString().split('T')[0]);
  const initial= (name) => name.toUpperCase().split(' ').map(n =>n[0]).join('')
  const [calendarVisible, setCalendarVisible] = useState(false); 
//  const [data, setData] = useState([]);
  //const [empdata, setempData] = useState([]);
  const displayDate = new Date(date).toLocaleDateString('en-GB', {
    day: 'numeric',
    month: 'short',
    year: 'numeric'
});
const present = empData.filter(
    employee => employee.status === 'P'
).length;

const attendance_mark = async (emp_id, status) => {
    try {
        const result = await updateAttendence(emp_id,date,status,token);
        setEmpData(prev =>prev.map(e =>e.emp_id === emp_id? { ...e, status: status }: e) );
        console.log(result);

    } catch(error) {
        console.log(error);
    }
}
  return (
    <ImageBackground source={require('../assets/bg.jpg')} style={styles.background}>         
        <View style={styles.head}>
              <TouchableOpacity>            
                  <Image source={require('../assets/profile.png')} style={styles.profile}/>   </TouchableOpacity> 
                  <TouchableOpacity onPress={() => setCalendarVisible(true)}>
                    <Text style={{  fontWeight: 'bold' , fontSize: 20, marginBottom: 10}} >
                           📅{displayDate}
                    </Text>
                </TouchableOpacity>
                  <TouchableOpacity>  
                   <Image source={require('../assets/menu.png')} style={styles.menu} />           
              </TouchableOpacity>

               <Modal visible={calendarVisible} animationType="slide" >
                 <View style={styles.calander}>
                        <View style={styles.calendermain}>
                            <Calendar 
                                markedDates={{[date]: {selected:true}}}
                                onDayPress={(day)=>{setdate(day.dateString);
                                  setCalendarVisible(false);
                                }}
                            />
                            <TouchableOpacity
                                style={styles.clenderclose} onPress={() => setCalendarVisible(false)}
                            >
                            <Text style={styles.clenderclosetext}> Close </Text>
                        </TouchableOpacity>
                    </View>
                </View>
               </Modal>
        </View>
        <View style={styles.container}>
             <View style={styles.border}>
                <Text style={styles.simpleHead}>Today’s Attendance</Text>
                <Text style={{fontSize:15, color:'#0b0c0bf1' }}>Present :  {present}/{empData.length}</Text>
                <Text style={{fontSize:15, color:'#bb29299f'}}>Absent : {empData.length- present}</Text>
            </View>
            <View style={styles.scroll}>
              <Text style={styles.simpleHead}>Active Employees</Text>
              
            <ScrollView>

              {empData.map(employee => (
                    <TouchableOpacity  key={employee.emp_id}  activeOpacity={0.8}>
                    <View style={[ styles.employeeList,
                          employee.status === 'P' && { backgroundColor: '#1b7a14bd' },
                          employee.status === 'A' && { backgroundColor: '#922929cc' }
                        ]}>
                        <View style={[styles.Avtar , {width: 40, height: 40,backgroundColor:'#e0bcbbb7',marginRight:15,}]}>
                        <Text style={{fontSize: 20, fontWeight: '500',}}>{initial(employee.name)}</Text>
                        </View>
                        <Text style={[styles.value,{ flex:1}]}>{employee.name}</Text>
                        <TouchableOpacity style={[styles.Avtar , {width: 30, height: 30,backgroundColor:'#37c74ab7',margin:4,}]} 
                                           onPress={() => attendance_mark(employee.emp_id, 'P')}>
                        <Text style={{fontSize: 20, fontWeight: '500', color:'#fffffff5'}}>P</Text></TouchableOpacity>
                        <TouchableOpacity style={[styles.Avtar , {width: 30, height: 30,backgroundColor:'#e4110ab7',margin:4,}]} 
                                           onPress={() => attendance_mark(employee.emp_id, 'A')}  >
                        <Text style={{fontSize: 20,  color:'#ffffffbe'}}>A</Text></TouchableOpacity>
                       
                    </View>
                    </TouchableOpacity>))}
            </ScrollView>
            </View>
        </View>
        </ImageBackground>
  );
}