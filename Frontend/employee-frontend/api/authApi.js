import { Platform } from 'react-native';

const DEV_MACHINE_IP = '192.168.1.103';
const API_HOST = Platform.OS === 'web' ? 'localhost' : DEV_MACHINE_IP;
const base_Url = `http://${API_HOST}:8080`;

async function request(url, options) {
        return await fetch(url, options);
    
}
 
export async function sendOTP(contect_no, role){
   
    const response= await request(`${base_Url}/${role}/login`, 
                            {method: 'POST', 
                             headers:{  "Content-Type" : "application/json" },
                             body:JSON.stringify({
                                "contect_no": contect_no
                             })
                            })
     const data = await response.json();
     if (!response.ok) {
            throw new Error(data.message || 'Something went wrong')
     }
        return data.message
    }

export async function verifyOTP(contect_no, role, otp){
    const response= await request(`${base_Url}/${role}/verify-otp`,
                                {method:'POST',
                                 headers:{"Content-Type": "application/json"},
                                 body:JSON.stringify({
                                        "contect_no":contect_no,
                                        "otp":otp
                                 })
                                })
    const data= await response.json();
    if(!response.ok){
        throw new Error(data.message || 'Something went wrong')
    }
    return data;

}
export async function getHomeData(token, role,date){
     const today = new Date();
     const formattedDate = today.toISOString().split('T')[0];
     let url = '';
     if(role.toLowerCase() == "admin"){
        url= `${base_Url}/${role}/attendance/home?date=${date || formattedDate}`
    }
    else{
        url= `${base_Url}/${role}/me`
     }
     return getData(token, url)
}

export async function getData(token, url){
   
    const res = await request(url,
                                {method: 'GET',
                                headers: {
                                        'Content-Type': 'application/json',
                                        'Authorization': `Bearer ${token}`  // 👈 token goes in header
                                        }
                                })
    const data= await res.json();
    if (!res.ok) throw new Error(data.message);
    return data;                                
}
export async function SignUpadmin(name,contect_no,email,business_name){
    const res = await request(`${base_Url}/admin/sign-up`,
                            {method: 'POST',
                            headers: {'Content-Type': 'application/json'},
                            body:JSON.stringify({
                                        "name": name,
                                        "contect_no":contect_no,
                                        "email": email,
                                        "business_name": business_name
                                 })
                            })

    const data= await res.json();
    if(!res.ok) throw new Error(data.message);
    return data;
}
export async function getAttendance( emp_id,token){
    const res = await request(`${base_Url}/admin/attendance/employee/${emp_id}`,
                            {method: 'GET',
                            headers: {'Content-Type': 'application/json',
                                     'Authorization': `Bearer ${token}`
                            },    
                            })

    const data= await res.json();
    if(!res.ok) throw new Error(data.message);
    return data;
}
//http://localhost:8080/admin/attendance/status
{
  
}
export async function updateAttendence(emp_id,attendance_date,status, token){
    const res = await request(`${base_Url}/admin/attendance/status`,
                            {method: 'POST',
                            headers: {'Content-Type': 'application/json',
                                 'Authorization': `Bearer ${token}`
                            },
                            body:JSON.stringify({
                                        "emp_id": emp_id,
                                         "attendance_date": attendance_date,
                                        "status": status
                                 })
                            })

    const data= await res.json();
    if(!res.ok) throw new Error(data.message);
    return data;
}
//export async function getAndUpdateAttendece()


