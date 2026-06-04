console.log('article.js 연결됨');

const modifyBtn = document.getElementById('modify-btn');

if (modifyBtn) {
    modifyBtn.addEventListener('click', event => {
        console.log('수정 버튼 클릭됨');

        const params = new URLSearchParams(location.search);
        const id = params.get('id');

        fetch(`/api/articles/${id}`, {
            method: 'PUT',
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                title: document.getElementById('title').value,
                content: document.getElementById('content').value
            })
        }).then(() => {
            alert('수정이 완료되었습니다.');
            location.replace(`/articles/${id}`);
        });
    });
}

const createButton = document.getElementById('create-btn');

if (createButton) {
    createButton.addEventListener('click', event => {
        console.log('등록 버튼 클릭됨');

        fetch('/api/articles', {
            method: 'POST',
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                title: document.getElementById('title').value,
                content: document.getElementById('content').value
            })
        }).then(() => {
            alert('등록 완료되었습니다.');
            location.replace('/articles');
        });
    });
}

const deleteButton = document.getElementById('delete-btn');

if (deleteButton) {
    deleteButton.addEventListener('click', event => {
        console.log('삭제 버튼 클릭됨');

        const id = location.pathname.split('/').pop();

        fetch(`/api/articles/${id}`, {
            method: 'DELETE'
        }).then(() => {
            alert('삭제가 완료되었습니다.');
            location.replace('/articles');
        });
    });
}