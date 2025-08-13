/**
 * 
 */

const userObject={
	
	init:function(){ //함수생성 이걸 호출해야 작동됨 // 버튼기능활성 
		const btnSave = document.getElementById('btn-save');
		const btnModify = document.getElementById('btn-modify');
		const btnDelete = document.getElementById('btn-delete');
		
		if(btnSave){
			btnSave.addEventListener('click', (e)=>{
				e.preventDefault(); //새로고침 방지
				this.insertUser();
			})	
		}	
		if(btnModify){                // 정보 수정 버튼
			btnModify.addEventListener('click', (e)=>{
				e.preventDefault();
				this.updateUser();     //함수실행
			})
		}
		if(btnDelete){    //회원 탈퇴 버튼
			btnDelete.addEventListener('click', (e)=>{
				e.preventDefault();
				this.deleteUser();
			})
		}
		
		
	},
	
	insertUser: function(){  //로그인 정보 받기
		const user = {
			username:document.getElementById("username").value,
			password:document.getElementById("password").value,
			email:document.getElementById("email").value
		}
			
		fetch('/auth/joinpage', {  //fetch로 보내기
			method: 'POST',
			headers: {
				'Content-Type': 'application/json; charset=UTF-8'
			},
			body: JSON.stringify(user)
		}).then(response=> response.json())
		.then(json=>{
			alert(json.data);
			if(json.status==400)
				return;
			window.location.href = "/auth/joinpage";
		}).catch(error=>{
			console.error("회원가입 오류 발생", error);
		})
			
	},
	
	updateUser: function(){    // 함수생성해서 아래 값을 가져오게 함, 회원정보 수정기능
		const user = {
			id: document.getElementById('id').value,
			username: document.getElementById('username').value,
			password: document.getElementById('password').value,
			email: document.getElementById('email').value,
		}
		
		fetch('/auth/info',{  //패치로 json형태로 보내기
			method: 'POST',
			headers: {
				'Content-Type': 'application/json; charset=UTF-8'
			},
			body: JSON.stringify(user)
		}).then(response=> response.json())
		.then(result=>{
			alert(result.data); // 서버에서 응답(response DTO)수정결과
			window.location.href = "/auth/info";
		}).catch(error=>{
			console.error("회원정보 수정 중 오류 발생", error);
	})
	
	},
	
	deleteUser: function() {
		
		const id = document.getElementById('id').value;
	
		fetch(`/auth/user?id=${id}`,{
			method: 'DELETE'
		}).then(response=> response.json())
		.then(result=>{
			alert(result.data);
			
			window.location.href = "/";
		}).catch(error=>{
			console.error("탈퇴 처리 중 오류 발생", error);
		
		})
	}
	
	
}

// 회원가입 기능을 위한 함수호출
userObject.init();