import { View, Text, ScrollView ,ImageBackground} from 'react-native'
import { styles } from '../styles'
import { Modal, TouchableOpacity } from 'react-native';
import { Calendar } from 'react-native-calendars';
import { useState } from 'react';
import { getAttendance } from '../api/authApi';

export default function EmployeeHome({navigation, route}){
    const{token, homeData }= route.params
     const emp = homeData.data  
     const initial= emp.name.split(' ').map(n =>n[0]).join('')
     const [calendarVisible, setCalendarVisible] = useState(false); 
     const [data, setData] = useState([]);
     const [empdata, setempData] = useState([]);
     const markedDates = {};

     const attendanceDetail= async() => {
        try{
            const emp_data= await getAttendance(emp.emp_id, token);
             console.log(data);
             setempData(emp_data.data);
             setCalendarVisible(true)
            }
        catch(error){
             console.log(error);
        }
     }
      empdata.forEach(element => {
        if(element.status === 'P'){
            markedDates[element.attendance_date]= {
            selected: true,
            selectedColor: 'green'
        };
        }
        if(element.status === 'A'){
            markedDates[element.attendance_date]= {
            selected: true,
            selectedColor: 'red'
        };
        }
        if(element.status === 'H'){
            markedDates[element.attendance_date]= {
            selected: true,
            selectedColor: 'orange'
        };
        }
      });
     return (
        <ImageBackground source={require('../assets/bg.jpg')} style={styles.background} resizeMode="cover">
    
            <View style={styles.headerView}>
                <View style={styles.Avtar}>
                    <Text style={styles.AvtarText}>{initial}</Text>
                </View>
                {/* Profile section */}
                <Text style={styles.EmployeeText}>{emp.name}</Text>  
                <Text style={styles.normalText1}>( {emp.role} )</Text>
            
                <View style={[styles.activeBadge, {backgroundColor:emp.active? 'rgba(46, 221, 99, 0.29)':'rgba(201, 57, 57, 0.33)'
                                                  ,borderColor: emp.active?'rgba(27, 247, 64, 0.9)':'#ff4444'}]}>
                    <Text style={{color: emp.active ? '#0bd32c' : '#ff4444'}}>● {emp.active ? 'Active' : 'Inactive'} </Text>
                </View>
            
            </View>
            <View style={{ flex: 3.5 }}>
                <View style={[styles.loginBox, 
                    { margin: 12, backgroundColor: 'rgba(10, 39, 58, 0.57)',},]}>
                                        
                    <Text style={styles.heading}>Employee Details</Text>
                    
                    <View style={styles.detailRow}>
                        <Text style={styles.label}>Name</Text>
                        <Text style={styles.value}>{emp.name}</Text>
                    </View>

                    <View style={styles.detailRow}>
                        <Text style={styles.label}>Role</Text>
                        <Text style={styles.value}>{emp.role}</Text>
                    </View>

                    <View style={styles.detailRow}>
                        <Text style={styles.label}>Contact</Text>
                        <Text style={styles.value}>{emp.contact}</Text>
                    </View>

                    <View style={styles.detailRow}>
                        <Text style={styles.label}>Address</Text>
                        <Text style={styles.value}>{emp.address}</Text>
                    </View>

                    <View style={styles.detailRow}>
                        <Text style={styles.label}>Daily Salary</Text>
                        <Text style={styles.value}>₹ {emp.dailySalary}</Text>
                    </View>

                    <View style={styles.detailRow}>
                        <Text style={styles.label}>Join Date</Text>
                        <Text style={styles.value}>{emp.joinDate}</Text>
                    </View>
                    <View style={styles.detailRow}>
                        <Text style={styles.label}>Advance</Text>
                        <Text style={styles.value}>{emp.advance}</Text>
                    </View>
                    <View style={styles.detailRow}>
                        <Text style={styles.label}>Total Salary</Text>
                        <Text style={styles.value}>{emp.totalSalary}</Text>
                    </View>
                    <TouchableOpacity
                    style={styles.attendence}
                    onPress={attendanceDetail}>
                    <Text style={{ color: 'white', fontWeight: 'bold' }} >
                        View Attendance
                    </Text>
                </TouchableOpacity>
                    </View>
                    </View>
                    <Modal visible={calendarVisible} animationType="slide" >
                    <View style={styles.calander}>
                        <View style={styles.calendermain}>
                            <Text style={styles.calenderHeader}>
                                Attendance Calendar
                            </Text>

                            <Calendar
                                markedDates={markedDates}
                            />

                            <TouchableOpacity
                                style={styles.clenderclose} onPress={() => setCalendarVisible(false)}
                            >
                            <Text style={styles.clenderclosetext}> Close </Text>
                        </TouchableOpacity>

                    </View>
                </View>
            </Modal>           
        </ImageBackground>
    )
}
